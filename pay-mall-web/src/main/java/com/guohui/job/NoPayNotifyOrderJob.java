package com.guohui.job;

import com.alipay.api.AlipayClient;
import com.alipay.api.domain.AlipayTradeQueryModel;
import com.alipay.api.request.AlipayTradeQueryRequest;
import com.alipay.api.response.AlipayTradeQueryResponse;
import com.guohui.service.IOrderService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.List;

/**
 * @Author: GuoHuI
 * @Date: 2025/11/30 18:50
 * @Version: v1.0.0
 * @Description: 未支付订单通知任务
 **/
@Slf4j
@Component
public class NoPayNotifyOrderJob {
    @Resource
    private IOrderService orderService;

    @Resource
    private AlipayClient alipayClient;

    @Scheduled(cron = "0/3 * * * * ?")
    public void execute() {
        try {
            log.info("未支付订单通知任务开始");
            List<String> orderIdList = orderService.queryNoPayNotifyOrder();
            for (String orderId : orderIdList) {
                AlipayTradeQueryRequest request = new AlipayTradeQueryRequest();
                AlipayTradeQueryModel model = new AlipayTradeQueryModel();
                model.setOutTradeNo(orderId);
                request.setBizModel(model);

                AlipayTradeQueryResponse alipayTradeQueryResponse = alipayClient.execute(request);
                String code = alipayTradeQueryResponse.getCode();
                if ("10000".equals(code)) {
                    orderService.changeOrderPaySuccess(orderId);
                }
            }
        } catch (Exception e) {
            log.error("未支付订单通知任务异常:{}", e.getMessage(), e);
        }
    }
}
