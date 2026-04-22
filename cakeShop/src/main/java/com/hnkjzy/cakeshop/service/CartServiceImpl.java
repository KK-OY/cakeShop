package com.hnkjzy.cakeshop.service;

import com.hnkjzy.cakeshop.entity.Cart;
import com.hnkjzy.cakeshop.mapper.CartMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 购物车业务实现类
 */
@Service
public class CartServiceImpl implements ICartService {

    @Autowired
    private CartMapper cartMapper;

    @Override
    public List<Cart> getUserCart(Integer userId) {
        return cartMapper.findByUserId(userId);
    }

    @Override
    public boolean addCart(Cart cart) {
        Cart existCart = cartMapper.findByUserIdAndProductId(cart.getUserId(), cart.getProductId());
        if (existCart != null) {
            // 已存在则累加数量
            return cartMapper.updateQuantity(existCart.getId(), existCart.getQuantity() + cart.getQuantity()) > 0;
        } else {
            return cartMapper.insert(cart) > 0;
        }
    }

    @Override
    public boolean updateCartQuantity(Integer cartId, Integer quantity) {
        return cartMapper.updateQuantity(cartId, quantity) > 0;
    }

    @Override
    public boolean removeFromCart(Integer cartId) {
        return cartMapper.deleteById(cartId) > 0;
    }
}
