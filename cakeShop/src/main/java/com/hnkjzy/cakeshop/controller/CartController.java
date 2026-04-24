package com.hnkjzy.cakeshop.controller;

import com.hnkjzy.cakeshop.entity.Cart;
import com.hnkjzy.cakeshop.entity.Result;
import com.hnkjzy.cakeshop.service.ICartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")

public class CartController {
    @Autowired
    private ICartService cartService;

    @GetMapping("/{userId}")
    public Result<List<Cart>> getCart(@PathVariable Integer userId) {
        return Result.success(cartService.getUserCart(userId));
    }

    @PostMapping
    public Result<String> addCart(@RequestBody Cart cart) {
        if (cartService.addCart(cart)) {
            return Result.success("添加成功");
        }
        return Result.error("添加失败");
    }

    @PutMapping("/{id}")
    public Result<String> updateQuantity(@PathVariable Integer id, @RequestParam Integer quantity) {
        if (cartService.updateCartQuantity(id, quantity)) {
            return Result.success("数量修改成功");
        }
        return Result.error("数量修改失败");
    }

    @DeleteMapping("/{id}")
    public Result<String> removeFromCart(@PathVariable Integer id) {
        if (cartService.removeFromCart(id)) {
            return Result.success("移除成功");
        }
        return Result.error("移除失败");
    }
}
