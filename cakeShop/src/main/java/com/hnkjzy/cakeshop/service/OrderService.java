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

// 已重构为 IOrderService + OrderServiceImpl，此类保留供参考（不再由 Spring 管理）
// @Service
public class OrderService {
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

    @Transactional
    public Order createOrderFromCart(Integer userId) {
        List<Cart> carts = cartMapper.findByUserId(userId);
        if (carts == null || carts.isEmpty()) {
            return null;
        }

        BigDecimal totalAmount = BigDecimal.ZERO;
        for (Cart cart : carts) {
            Product product = productMapper.findById(cart.getProductId());
            if(product != null) {
                totalAmount = totalAmount.add(product.getPrice().multiply(new BigDecimal(cart.getQuantity())));
            }
        }

        Order order = new Order();
        order.setUserId(userId);
        order.setOrderNo(UUID.randomUUID().toString().replace("-", "").substring(0, 16).toUpperCase());
        order.setTotalAmount(totalAmount);
        order.setStatus(0); // 0         ?
        orderMapper.insert(order);


        //遍历购物车商品，根据商品id获取具体商品，添加到订单项（订单详情）
        for (Cart cart : carts) {
            Product product = productMapper.findById(cart.getProductId());
            if(product != null) {
                OrderItem item = new OrderItem();
                item.setOrderId(order.getId());
                item.setProductId(cart.getProductId());
                item.setQuantity(cart.getQuantity());
                item.setPrice(product.getPrice());
                orderItemMapper.insert(item);
            }
        }
        cartMapper.deleteByUserId(order.getUserId());
        return order;
    }

    public List<Order> getUserOrders(Integer userId) {
        List<Order> orders = orderMapper.findByUserId(userId);
        for (Order order : orders) {
            order.setOrderItems(orderItemMapper.findByOrderId(order.getId()));
        }
        return orders;
    }

    @Transactional
    public boolean payOrder(Integer orderId) {
        Order order = orderMapper.findById(orderId);
        if (order == null || order.getStatus() != 0) {
            return false;
        }
        
        int rows = userMapper.deductBalance(order.getUserId(), order.getTotalAmount());
        if (rows > 0) {
            return orderMapper.updateStatus(orderId, 1) > 0;
        } else {
            //             (            )
            throw new RuntimeException("Insufficient balance");
        }
    }
}
