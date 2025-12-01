package com.guohui.controller;

import com.guohui.common.constants.Constants;
import com.guohui.common.response.Response;
import com.guohui.service.ILoginService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * @Author: GuoHuI
 * @Date: 2025/11/28 01:56
 * @Version: v1.0.0
 * @Description: 登录控制器
 **/
@Slf4j
@RestController()
@CrossOrigin("*")
@RequestMapping("/api/v1/weixin/login/")
public class LoginController {
    @Resource
    private ILoginService loginService;

    /**
     *  创建微信二维码ticket
     *  http://guohui.natapp1.cc/api/v1/weixin/login/weixin_qrcode_ticket
     *  @return Response<String>
     */
    @RequestMapping(value = "weixin_qrcode_ticket", method = RequestMethod.GET)
    public Response<String> weixinQrCodeTicket() {
        try {
            String ticket = loginService.createQrCodeTicket();
            log.info("创建微信二维码ticket成功：{}", ticket);
            return Response.<String>builder()
                    .code(Constants.ResponseCode.SUCCESS.getCode())
                    .info(Constants.ResponseCode.SUCCESS.getInfo())
                    .data(ticket)
                    .build();
        } catch (Exception e) {
            log.error("创建微信二维码ticket失败", e);
            return Response.<String>builder()
                    .code(Constants.ResponseCode.UN_ERROR.getCode())
                    .info(Constants.ResponseCode.UN_ERROR.getInfo())
                    .build();
        }
    }

    /**
     *  检查登录状态
     *  @param ticket 微信二维码ticket
     *  @return Response<String>
     */
    @RequestMapping(value = "check_login", method = RequestMethod.GET)
    public Response<String> checkLogin(@RequestParam String ticket) {
        try {
            String openid = loginService.checkLogin(ticket);
            log.info("检查登录状态成功：{}", openid);
            if (openid == null) {
                return Response.<String>builder()
                        .code(Constants.ResponseCode.NO_LOGIN.getCode())
                        .info(Constants.ResponseCode.NO_LOGIN.getInfo())
                        .build();
            }
            return Response.<String>builder()
                    .code(Constants.ResponseCode.SUCCESS.getCode())
                    .info(Constants.ResponseCode.SUCCESS.getInfo())
                    .data(openid)
                    .build();
        } catch (Exception e) {
            log.error("检查登录状态失败", e);
            return Response.<String>builder()
                    .code(Constants.ResponseCode.UN_ERROR.getCode())
                    .info(Constants.ResponseCode.UN_ERROR.getInfo())
                    .build();
        }
    }
}
