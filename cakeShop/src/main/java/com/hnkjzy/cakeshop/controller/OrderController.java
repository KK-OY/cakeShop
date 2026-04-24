package com.hnkjzy.cakeshop.controller;

import com.hnkjzy.cakeshop.entity.Order;
import com.hnkjzy.cakeshop.entity.Result;
import com.hnkjzy.cakeshop.service.IOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")

public class OrderController {

    @Autowired
    private IOrderService orderService;

    /** 从购物车结算下单 */
    @PostMapping("/{userId}")
    public Result<Order> createOrder(@PathVariable Integer userId) {
        try {
            Order order = orderService.createOrderFromCart(userId);
            if (order != null) {
                return Result.success(order);
            }
            return Result.error("购物车为空，无法下单");
        } catch (RuntimeException e) {
            return Result.error(e.getMessage());
        }
    }

    /** 获取用户订单列表 */
    @GetMapping("/{userId}")
    public Result<List<Order>> getOrders(@PathVariable Integer userId) {
        return Result.success(orderService.getUserOrders(userId));
    }

    /** 支付订单 */
    @PutMapping("/{id}/pay")
    public Result<String> payOrder(@PathVariable Integer id) {
        try {
            if (orderService.payOrder(id)) {
                return Result.success("支付成功");
            }
            return Result.error("订单状态异常");
        } catch (RuntimeException e) {
            return Result.error(e.getMessage());
        }
    }
}

