package com.guohui.config;

import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import com.google.common.eventbus.EventBus;
import com.guohui.listener.OrderPaySuccessListener;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.concurrent.TimeUnit;

/**
 * @Author: GuoHuI
 * @Date: 2025/11/27 22:57
 * @Version: v1.0.0
 * @Description: 缓存配置类
 **/
@Configuration
public class GuavaConfig {
    public static final String WEIXIN_ACCESS_TOKEN = "weixinAccessToken";

    public static final String OPENID_TOKEN = "openidToken";
    /**
     * 微信access_token缓存时间，默认7200秒
     */
    public static final int WEIXIN_ACCESS_TOKEN_CACHE_EXPIRE = 7200;

    @Bean(name = WEIXIN_ACCESS_TOKEN)
    public Cache<String, String> weixinAccessTokenCache() {
        return CacheBuilder.newBuilder()
                .expireAfterWrite(2, TimeUnit.HOURS)
                .build();
    }

    @Bean(name = OPENID_TOKEN)
    public Cache<String, String> openidTokenCache() {
        return CacheBuilder.newBuilder()
                .expireAfterWrite(1, TimeUnit.HOURS)
                .build();
    }

    /**
     * 订单支付成功事件总线
     */
    @Bean
    public EventBus eventBusListener(OrderPaySuccessListener orderPaySuccessListener) {
        EventBus eventBus = new EventBus();
        eventBus.register(orderPaySuccessListener);
        return eventBus;
    }
}
