package com.guohui.common.constants;

import org.springframework.beans.factory.annotation.Value;

import javax.annotation.Resource;

/**
 * @Author: GuoHuI
 * @Date: 2025/11/28 01:28
 * @Version: v1.0.0
 * @Description: 微信公众号相关常量
 **/
public class WeixinConstants {
    @Value("${weixin.config.app-id}")
    public String appid;
    @Value("${weixin.config.app-secret}")
    public String appSecret;
    @Value("${weixin.config.template_id}")
    public String template_id;
}
