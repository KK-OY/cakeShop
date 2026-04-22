package com.hnkjzy.cakeshop.service;

import com.hnkjzy.cakeshop.entity.Order;
import java.util.List;

/**
 * 订单业务接口
 */
public interface IOrderService {

    /**
     * 从购物车创建订单：
     * 计算总价 → 生成订单主表 → 写入订单子项 → 扣减库存 → 清空购物车
     * @return 创建成功的 Order 对象，购物车为空时返回 null
     */
    Order createOrderFromCart(Integer userId);

    /** 获取用户全部订单（含子项及商品信息） */
    List<Order> getUserOrders(Integer userId);

    /**
     * 支付指定订单：
     * 校验订单状态 → 扣减余额（余额不足抛出 RuntimeException） → 更新状态为已支付
     */
    boolean payOrder(Integer orderId);
}
