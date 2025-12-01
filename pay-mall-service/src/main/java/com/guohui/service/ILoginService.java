package com.guohui.service;

import java.io.IOException;

/**
 * @Author: GuoHuI
 * @Date: 2025/11/27 23:10
 * @Version: v1.0.0
 * @Description: 登录服务接口
 **/
public interface ILoginService {

    /**
     * 创建微信二维码ticket
     * @return String
     * @throws Exception
     */
    String createQrCodeTicket() throws Exception;

    /**
     * 检查登录状态
     * @param ticket 微信二维码ticket
     * @return String
     * @throws Exception
     */
    String checkLogin(String ticket);

    /**
     * 保存登录信息
     * @param ticket 微信二维码ticket
     * @param openid 微信用户openid
     */
    void saveLoginState(String ticket, String openid) throws Exception;
}
