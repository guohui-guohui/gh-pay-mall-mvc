package com.guohui.service;

import com.guohui.domain.req.ShopCartReq;
import com.guohui.domain.res.PayOrderRes;

import java.util.List;

/**
 * @Author: GuoHuI
 * @Date: 2025/11/28 23:30
 * @Version: v1.0.0
 * @Description: 订单服务接口
 **/
public interface IOrderService {
    /**
     * 创建订单
     * @param shopCartReq 购物车请求参数
     * @return 订单响应结果
     */
    PayOrderRes createOrder(ShopCartReq shopCartReq) throws Exception;

    /**
     * 修改订单支付成功
     * @param orderId 订单编号
     */
    void changeOrderPaySuccess(String orderId);

    /**
     * 查询未支付订单
     * @return 订单编号列表
     */
    List<String> queryNoPayNotifyOrder();

    /**
     * 查询超时未支付订单
     * @return 订单编号列表
     */
    List<String> queryTimeoutCloseOrderList();

    /**
     * 关闭订单
     * @param orderId 订单编号
     * @return 是否修改成功
     */
    boolean changeOrderClose(String orderId);
}
