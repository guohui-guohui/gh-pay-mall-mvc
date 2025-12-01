package com.guohui.service.impl;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alipay.api.AlipayClient;
import com.alipay.api.request.AlipayTradePagePayRequest;
import com.google.common.eventbus.EventBus;
import com.guohui.common.constants.Constants;
import com.guohui.dao.IOrderDao;
import com.guohui.domain.po.PayOrder;
import com.guohui.domain.req.ShopCartReq;
import com.guohui.domain.res.PayOrderRes;
import com.guohui.domain.vo.ProductVO;
import com.guohui.service.IOrderService;
import com.guohui.service.rpc.ProductRPC;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.Collections;
import java.util.Date;
import java.util.List;

/**
 * @Author: GuoHuI
 * @Date: 2025/11/28 23:31
 * @Version: v1.0.0
 * @Description: 订单服务实现类
 **/
@Slf4j
@Service
public class OrderServiceImpl implements IOrderService {

    @Value("${alipay.notify_url}")
    private String notifyUrl;
    @Value("${alipay.return_url}")
    private String returnUrl;
    
    @Resource
    private IOrderDao orderDao;

    @Resource
    private ProductRPC productRPC;

    @Resource
    private AlipayClient alipayClient;

    @Resource
    private EventBus eventBus;


    /**
     * 创建订单
     *
     * @param shopCartReq 购物车请求参数
     * @return 订单响应结果
     */
    @Override
    public PayOrderRes createOrder(ShopCartReq shopCartReq) throws Exception {
        // 查询当前用户是否存在未支付订单
        PayOrder payOrderReq = new PayOrder();
        payOrderReq.setUserId(shopCartReq.getUserId());
        payOrderReq.setProductId(shopCartReq.getProductId());
        PayOrder unpayOrder = orderDao.queryUnpayOrder(payOrderReq);
        //
        if (unpayOrder != null && StringUtils.equals(unpayOrder.getStatus(), Constants.OrderStatusEnum.PAY_WAIT.getCode())) {
            log.info("用户已存在未支付订单：userId={}, orderId={}, productId={}, productName={}",
                    unpayOrder.getUserId(), unpayOrder.getOrderId(), unpayOrder.getProductId(), unpayOrder.getProductName());
            // 如果存在未支付订单，返回该订单
            return PayOrderRes.builder()
                    .userId(unpayOrder.getUserId())
                    .orderId(unpayOrder.getOrderId())
                    .payUrl(unpayOrder.getPayUrl())
                    .build();
        } else if (unpayOrder != null && StringUtils.equals(unpayOrder.getStatus(), Constants.OrderStatusEnum.CREATE.getCode())) {
            log.info("用户已存在未未创建支付单：userId={}, orderId={}, productId={}, productName={}",
                    unpayOrder.getUserId(), unpayOrder.getOrderId(), unpayOrder.getProductId(), unpayOrder.getProductName());
            PayOrder payOrder = doPrepayOrder(unpayOrder);
            return PayOrderRes.builder()
                    .orderId(payOrder.getOrderId())
                    .payUrl(payOrder.getPayUrl())
                    .build();
        }

        // 查询商品 创建订单
        ProductVO productVO = productRPC.getProductById(shopCartReq.getProductId());

        String orderId = System.currentTimeMillis() + RandomStringUtils.randomNumeric(3);
        PayOrder buildPayOrder = PayOrder.builder()
                .userId(shopCartReq.getUserId())
                .productId(shopCartReq.getProductId())
                .productName(productVO.getProductName())
                .orderId(orderId)
                .orderTime(new Date())
                .totalAmount(productVO.getPrice())
                .createTime(new Date())
                .updateTime(new Date())
                .status(Constants.OrderStatusEnum.CREATE.getCode())
                .build();
        orderDao.insert(buildPayOrder);

        // 创建支付单
        PayOrder payOrder = doPrepayOrder(buildPayOrder);

        return PayOrderRes.builder()
                .userId(shopCartReq.getUserId())
                .orderId(orderId)
                .payUrl(payOrder.getPayUrl())
                .build();
    }

    /**
     * 创建支付订单
     * @param payOrder 支付订单
     * @return 支付订单
     */
    private PayOrder doPrepayOrder(PayOrder payOrder) throws Exception {
        AlipayTradePagePayRequest request = new AlipayTradePagePayRequest();
        request.setNotifyUrl(notifyUrl);
        request.setReturnUrl(returnUrl);

        JSONObject bizContent = new JSONObject();
        bizContent.put("out_trade_no", payOrder.getOrderId());
        //四舍五入
        bizContent.put("total_amount", payOrder.getTotalAmount().setScale(2, BigDecimal.ROUND_HALF_UP).toString());
        bizContent.put("subject", payOrder.getProductName());
        bizContent.put("product_code", "FAST_INSTANT_TRADE_PAY");
        request.setBizContent(bizContent.toString());

        String form = alipayClient.pageExecute(request).getBody();

        PayOrder aliPayOrder = new PayOrder();
        aliPayOrder.setOrderId(payOrder.getOrderId());
        aliPayOrder.setPayUrl(form);
        aliPayOrder.setStatus(Constants.OrderStatusEnum.PAY_WAIT.getCode());

        orderDao.updateOrderPayInfo(aliPayOrder);

        return payOrder;
    }

    /**
     * 修改订单支付成功
     *
     * @param orderId 订单编号
     */
    @Override
    public void changeOrderPaySuccess(String orderId) {
        PayOrder payOrderReq = new PayOrder();
        payOrderReq.setOrderId(orderId);
        payOrderReq.setStatus(Constants.OrderStatusEnum.PAY_SUCCESS.getCode());
        orderDao.changeOrderPaySuccess(payOrderReq);

        eventBus.post(JSON.toJSONString(payOrderReq));
    }

    /**
     * 查询未支付订单
     *
     * @return 订单编号列表
     */
    @Override
    public List<String> queryNoPayNotifyOrder() {
        return orderDao.queryNoPayNotifyOrder();
    }

    /**
     * 查询超时未支付订单
     *
     * @return 订单编号列表
     */
    @Override
    public List<String> queryTimeoutCloseOrderList() {
        return orderDao.queryTimeoutCloseOrderList();
    }

    /**
     * 关闭订单
     *
     * @param orderId 订单编号
     * @return 是否修改成功
     */
    @Override
    public boolean changeOrderClose(String orderId) {
        return orderDao.changeOrderClose(orderId);
    }
}
