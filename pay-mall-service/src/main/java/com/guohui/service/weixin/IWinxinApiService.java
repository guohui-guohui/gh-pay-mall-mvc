package com.guohui.service.weixin;

import com.guohui.domain.vo.WeixinTemplateMessageVO;
import com.guohui.domain.req.WeixinQrCodeReq;
import com.guohui.domain.res.WeixinQrCodeRes;
import com.guohui.domain.res.WeixinTokenRes;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;
import retrofit2.http.Query;

/**
 * @Author: GuoHuI
 * @Date: 2025/11/27 22:20
 * @Version: v1.0.0
 * @Description: 微信API接口服务 retrofit2
 **/
public interface IWinxinApiService {
    /**
     * 获取access_token
     * <a href="https://developers.weixin.qq.com/doc/offiaccount/Basic_Information/Get_access_token.html">...</a>
     * @param grantType 授权类型，填写client_credential
     * @param appid 第三方用户唯一凭证
     * @param secret 第三方用户唯一凭证密钥
     * @return 微信获取access_token响应结果
     */
    @POST("cgi-bin/token")
    Call<WeixinTokenRes> getToken(
            @Query("grant_type") String grantType,
            @Query("appid") String appid,
            @Query("secret") String secret);

    /**
     * 创建二维码
     * <a href="https://developers.weixin.qq.com/doc/offiaccount/Account_Management/Generating_a_Parametric_QR_Code.html">...</a>
     * @param accessToken 调用接口凭证
     * @param weixinQrCodeReq 微信二维码请求参数
     * @return 微信二维码响应结果
     */
    @POST("cgi-bin/qrcode/create")
    Call<WeixinQrCodeRes> createQrCode(
            @Query("access_token") String accessToken,
            @Body WeixinQrCodeReq weixinQrCodeReq);

    /**
     * 发送模板消息
     * <a href="https://developers.weixin.qq.com/doc/offiaccount/Message_Management/Template_Message_Interface.html">...</a>
     * @param accessToken 调用接口凭证
     * @param weixinTemplateMessageVO 模板消息VO
     * @return 响应结果
     */
    @POST("cgi-bin/message/template/send")
    Call<Void> sendMessage(
            @Query("access_token") String accessToken,
            @Body WeixinTemplateMessageVO weixinTemplateMessageVO);
}
