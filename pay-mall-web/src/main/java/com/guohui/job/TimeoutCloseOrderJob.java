package com.guohui.job;

import com.alipay.api.AlipayClient;
import com.guohui.service.IOrderService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.List;

/**
 * @Author: GuoHuI
 * @Date: 2025/11/30 18:52
 * @Version: v1.0.0
 * @Description: 超时未支付订单关闭任务
 **/
@Slf4j
@Component
public class TimeoutCloseOrderJob {
    @Resource
    private IOrderService orderService;

    @Scheduled(cron = "0 0/10 * * * ?")
    public void execute() {
        try {
            log.info("超时30分钟未支付订单关闭任务开始");
            List<String> orderIdList = orderService.queryTimeoutCloseOrderList();
            if (orderIdList.isEmpty()) {
                log.info("无超时未支付订单");
                return;
            }
            for (String orderId : orderIdList) {
                orderService.changeOrderClose(orderId);
            }
        } catch (Exception e) {
            log.error("超时未支付订单关闭任务异常:{}", e.getMessage(), e);
        }
    }
}
