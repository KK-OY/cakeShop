package com.hnkjzy.cakeshop.service;

import com.hnkjzy.cakeshop.entity.Cart;
import com.hnkjzy.cakeshop.entity.Order;
import com.hnkjzy.cakeshop.entity.OrderItem;
import com.hnkjzy.cakeshop.entity.Product;
import com.hnkjzy.cakeshop.mapper.CartMapper;
import com.hnkjzy.cakeshop.mapper.OrderItemMapper;
import com.hnkjzy.cakeshop.mapper.OrderMapper;
import com.hnkjzy.cakeshop.mapper.ProductMapper;
import com.hnkjzy.cakeshop.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

/**
 * 订单业务实现类
 */
@Service
public class OrderServiceImpl implements IOrderService {

    @Autowired
    private OrderMapper orderMapper;
    @Autowired
    private OrderItemMapper orderItemMapper;
    @Autowired
    private CartMapper cartMapper;
    @Autowired
    private ProductMapper productMapper;
    @Autowired
    private UserMapper userMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Order createOrderFromCart(Integer userId) {
        // 1. 取出该用户的购物车（含商品信息）
        List<Cart> carts = cartMapper.findByUserId(userId);
        if (carts == null || carts.isEmpty()) {
            return null;
        }

        // 2. 计算总金额，同时校验库存
        BigDecimal totalAmount = BigDecimal.ZERO;
        for (Cart cart : carts) {
            Product product = productMapper.findById(cart.getProductId());
            if (product == null) {
                throw new RuntimeException("商品不存在，ID=" + cart.getProductId());
            }
            if (product.getStock() < cart.getQuantity()) {
                throw new RuntimeException("商品库存不足：" + product.getName());
            }
            totalAmount = totalAmount.add(product.getPrice().multiply(new BigDecimal(cart.getQuantity())));
        }

        // 3. 生成订单主记录
        Order order = new Order();
        order.setUserId(userId);
        order.setOrderNo(UUID.randomUUID().toString().replace("-", "").substring(0, 16).toUpperCase());
        order.setTotalAmount(totalAmount);
        order.setStatus(0); // 0=待支付
        orderMapper.insert(order);

        // 4. 遍历购物车，写入订单子项并扣减库存
        for (Cart cart : carts) {
            Product product = productMapper.findById(cart.getProductId());
            if (product != null) {
                // 写入订单明细
                OrderItem item = new OrderItem();
                item.setOrderId(order.getId());
                item.setProductId(cart.getProductId());
                item.setQuantity(cart.getQuantity());
                item.setPrice(product.getPrice());
                orderItemMapper.insert(item);

                // 扣减库存（乐观锁防超卖）
                int affected = productMapper.deductStock(cart.getProductId(), cart.getQuantity());
                if (affected == 0) {
                    throw new RuntimeException("扣减库存失败，商品：" + product.getName() + "，请刷新后重试");
                }
            }
        }

        // 5. 清空该用户的购物车
        cartMapper.deleteByUserId(userId);
        return order;
    }

    @Override
    public List<Order> getUserOrders(Integer userId) {
        List<Order> orders = orderMapper.findByUserId(userId);
        for (Order order : orders) {
            order.setOrderItems(orderItemMapper.findByOrderId(order.getId()));
        }
        return orders;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean payOrder(Integer orderId) {
        Order order = orderMapper.findById(orderId);
        if (order == null || order.getStatus() != 0) {
            return false; // 订单不存在或已支付
        }

        // 扣减用户余额（MySql 行级锁：balance >= amount 才执行）
        int rows = userMapper.deductBalance(order.getUserId(), order.getTotalAmount());
        if (rows > 0) {
            return orderMapper.updateStatus(orderId, 1) > 0; // 1=已支付
        } else {
            // 余额不足，触发事务回滚
            throw new RuntimeException("余额不足，请先充值");
        }
    }
}
