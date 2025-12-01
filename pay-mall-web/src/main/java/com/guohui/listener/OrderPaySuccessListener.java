package com.guohui.listener;

import com.google.common.eventbus.Subscribe;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * @Author: GuoHuI
 * @Date: 2025/11/30 18:39
 * @Version: v1.0.0
 * @Description: 支付成功回调消息
 **/
@Slf4j
@Component
public class OrderPaySuccessListener {

    @Subscribe
    public void handleOrderPaySuccessEvent(String paySuccessMessage) {
        log.info("订单支付成功消息：{},接下来可继续执行发货... 事情！！！", paySuccessMessage);
    }
}
