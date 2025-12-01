package com.guohui.config;

import com.alipay.api.AlipayClient;
import com.alipay.api.DefaultAlipayClient;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @Author: GuoHuI
 * @Date: 2025/11/30 14:41
 * @Version: v1.0.0
 * @Description: 支付宝配置类
 **/
@Configuration
@EnableConfigurationProperties(AliPayConfigProperties.class)
public class AliPayConfig {
    @Bean(name = "alipayConfig")
    public AlipayClient alipayClient(AliPayConfigProperties aliPayConfigProperties) {
        return new DefaultAlipayClient(
                aliPayConfigProperties.getGatewayUrl(),
                aliPayConfigProperties.getApp_id(),
                aliPayConfigProperties.getMerchant_private_key(),
                aliPayConfigProperties.getFormat(),
                aliPayConfigProperties.getCharset(),
                aliPayConfigProperties.getAlipay_public_key(),
                aliPayConfigProperties.getSign_type());
     }
}
