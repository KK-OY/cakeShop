package com.hnkjzy.cakeshop.service;

import com.hnkjzy.cakeshop.entity.Cart;
import com.hnkjzy.cakeshop.mapper.CartMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

// 已重构为 ICartService + CartServiceImpl，此类保留供参考（不再由 Spring 管理）
// @Service
public class CartService {
    @Autowired
    private CartMapper cartMapper;

    public List<Cart> getUserCart(Integer userId) {
        return cartMapper.findByUserId(userId);
    }

    public boolean addCart(Cart cart) {
        Cart existCart = cartMapper.findByUserIdAndProductId(cart.getUserId(), cart.getProductId());
        if (existCart != null) {
            return cartMapper.updateQuantity(existCart.getId(), existCart.getQuantity() + cart.getQuantity()) > 0;
        } else {
            return cartMapper.insert(cart) > 0;
        }
    }

    public boolean updateCartQuantity(Integer cartId, Integer quantity) {
        return cartMapper.updateQuantity(cartId, quantity) > 0;
    }

    public boolean removeFromCart(Integer cartId) {
        return cartMapper.deleteById(cartId) > 0;
    }
}
