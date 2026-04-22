package com.hnkjzy.cakeshop.service;

import com.hnkjzy.cakeshop.entity.Cart;
import java.util.List;

/**
 * 购物车业务接口
 */
public interface ICartService {

    /** 获取指定用户的购物车列表（含商品信息） */
    List<Cart> getUserCart(Integer userId);

    /** 加入购物车，若商品已存在则数量累加 */
    boolean addCart(Cart cart);

    /** 修改购物车中某项的数量 */
    boolean updateCartQuantity(Integer cartId, Integer quantity);

    /** 从购物车移除某项 */
    boolean removeFromCart(Integer cartId);
}
