package com.guouhi.test.service;

import com.alibaba.fastjson.JSON;
import com.guohui.Application;
import com.guohui.domain.req.ShopCartReq;
import com.guohui.domain.res.PayOrderRes;
import com.guohui.service.IOrderService;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import javax.annotation.Resource;

/**
 * @Author: GuoHuI
 * @Date: 2025/11/29 00:13
 * @Version: v1.0.0
 * @Description: 订单服务测试类
 **/
@Slf4j
@RunWith(SpringRunner.class)
@SpringBootTest(classes = Application.class)
public class OrderServiceTest {
    @Resource
    private IOrderService orderService;

    @Test
    public void createOrder() throws Exception {
        ShopCartReq shopCartReq = new ShopCartReq();
        shopCartReq.setUserId("gh");
        shopCartReq.setProductId("10000");
        PayOrderRes payOrderRes = orderService.createOrder(shopCartReq);
        log.info("请求参数：{}", JSON.toJSONString(shopCartReq));
        log.info("创建订单结果：{}", JSON.toJSONString(payOrderRes));
    }
}
