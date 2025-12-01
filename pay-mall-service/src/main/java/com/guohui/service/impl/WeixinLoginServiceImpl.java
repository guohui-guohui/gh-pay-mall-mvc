package com.guohui.service.impl;

import com.google.common.cache.Cache;
import com.guohui.domain.vo.WeixinTemplateMessageVO;
import com.guohui.domain.req.WeixinQrCodeReq;
import com.guohui.domain.res.WeixinQrCodeRes;
import com.guohui.domain.res.WeixinTokenRes;
import com.guohui.service.ILoginService;
import com.guohui.service.weixin.IWinxinApiService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import retrofit2.Call;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.Map;

/**
 * @Author: GuoHuI
 * @Date: 2025/11/27 23:15
 * @Version: v1.0.0
 * @Description: 微信登录服务实现类
 **/
@Service
public class WeixinLoginServiceImpl implements ILoginService {
    @Resource
    private Cache<String, String> weixinAccessToken;

    @Resource
    private IWinxinApiService weixinApiService;

    @Resource
    private Cache<String, String> openidToken;

    @Value("${weixin.config.app-id}")
    private String appid;

    @Value("${weixin.config.app-secret}")
    private String appSecret;

    @Value("${weixin.config.template_id}")
    private String template_id;

    /**
     * 创建微信二维码ticket
     *
     * @return String
     * @throws Exception
     */
    @Override
    public String createQrCodeTicket() throws Exception {
        // 获取微信access_token
        String accessToken = weixinAccessToken.getIfPresent(appid);
        if (accessToken == null) {
            Call<WeixinTokenRes> call =
                    weixinApiService.getToken("client_credential", appid, appSecret);
            WeixinTokenRes weixinTokenRes = call.execute().body();
            assert weixinTokenRes != null;
            accessToken = weixinTokenRes.getAccess_token();
            weixinAccessToken.put(appid, accessToken);
        }

        // 生成微信二维码ticket
        WeixinQrCodeReq weixinQrCodeReq = WeixinQrCodeReq.builder()
                .expire_seconds(2592000)
                .action_name(WeixinQrCodeReq.ActionNameTypeVO.QR_SCENE.getCode())
                .action_info(WeixinQrCodeReq.ActionInfo.builder()
                        .scene(WeixinQrCodeReq.ActionInfo.Scene.builder()
                                .scene_id(100601)
                                .build())
                        .build())
                .build();

        Call<WeixinQrCodeRes> call = weixinApiService.createQrCode(accessToken, weixinQrCodeReq);
        WeixinQrCodeRes weixinQrCodeRes = call.execute().body();
        assert weixinQrCodeRes != null;
        return weixinQrCodeRes.getTicket();
    }

    /**
     * 检查登录状态
     *
     * @param ticket 微信二维码ticket
     * @return String
     * @throws Exception
     */
    @Override
    public String checkLogin(String ticket) {
        return openidToken.getIfPresent(ticket);
    }

    /**
     * 保存登录信息
     *
     * @param ticket 微信二维码ticket
     * @param openid 微信用户openid
     */
    @Override
    public void saveLoginState(String ticket, String openid) throws Exception {
        openidToken.put(ticket, openid);

        // 1. 获取 accessToken 【实际业务场景，按需处理下异常】
        String accessToken = weixinAccessToken.getIfPresent(appid);
        if (null == accessToken){
            Call<WeixinTokenRes> call = weixinApiService.getToken("client_credential", appid, appSecret);
            WeixinTokenRes weixinTokenRes = call.execute().body();
            assert weixinTokenRes != null;
            accessToken = weixinTokenRes.getAccess_token();
            weixinAccessToken.put(appid, accessToken);
        }

        // 2. 发送模板消息
        Map<String, Map<String, String>> data = new HashMap<>();
        WeixinTemplateMessageVO.put(data, WeixinTemplateMessageVO.TemplateKey.USER, openid);

        WeixinTemplateMessageVO templateMessageDTO = new WeixinTemplateMessageVO(openid, template_id);
        templateMessageDTO.setUrl("https://baidu.com");
        templateMessageDTO.setData(data);

        Call<Void> call = weixinApiService.sendMessage(accessToken, templateMessageDTO);
        call.execute();
    }
}
