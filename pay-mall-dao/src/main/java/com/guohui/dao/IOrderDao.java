package com.guohui.dao;

import com.guohui.domain.po.PayOrder;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * @Author: GuoHuI
 * @Date: 2025/11/28 23:12
 * @Version: v1.0.0
 * @Description: 支付订单数据访问接口
 **/
@Mapper
public interface IOrderDao {
    /**
     * 根据id查询支付订单
     * @param id
     * @return
     */
    PayOrder selectById(String id);

    /**
     * 更新支付订单
     * @param payOrder
     */
    void update(PayOrder payOrder);

    /**
     * 插入支付订单
     * @param payOrder
     */
    void insert(PayOrder payOrder);

    /**
     * 查询未支付订单
     * @param payOrder
     * @return
     */
    PayOrder queryUnpayOrder(PayOrder payOrder);

    /**
     * 更新支付订单支付信息
     * @param aliPayOrder
     */
    void updateOrderPayInfo(PayOrder aliPayOrder);
    /**
     * 修改订单支付成功
     * @param order
     */
    void changeOrderPaySuccess(PayOrder order);

    List<String> queryNoPayNotifyOrder();

    List<String> queryTimeoutCloseOrderList();

    boolean changeOrderClose(String orderId);
}
