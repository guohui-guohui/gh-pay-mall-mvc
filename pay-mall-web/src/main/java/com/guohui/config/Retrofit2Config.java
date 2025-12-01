package com.guohui.config;

import com.guohui.service.weixin.IWinxinApiService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import retrofit2.Retrofit;
import retrofit2.converter.jackson.JacksonConverterFactory;

/**
 * @Author: GuoHuI
 * @Date: 2025/11/27 23:04
 * @Version: v1.0.0
 * @Description: Retrofit2配置类
 **/
@Slf4j
@Configuration
public class Retrofit2Config {
    public static final String WEIXIN_API_BASE_URL = "https://api.weixin.qq.com/";

    @Bean
    public Retrofit getRetrofit() {
        return new Retrofit.Builder()
                .baseUrl(WEIXIN_API_BASE_URL)
                .addConverterFactory(JacksonConverterFactory.create())
                .build();
    }
    @Bean
    public IWinxinApiService winxinApiService() {
        return getRetrofit().create(IWinxinApiService.class);
    }
}
