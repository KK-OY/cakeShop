package com.hnkjzy.cakeshop.service;

import com.hnkjzy.cakeshop.entity.User;
import java.math.BigDecimal;

/**
 * 用户业务接口
 */
public interface IUserService {

    /** 登录：返回用户对象，失败返回 null */
    User login(String username, String password);

    /** 注册：用户名已存在返回 false */
    boolean register(User user);

    /** 根据 id 查询用户 */
    User getUserById(Integer id);

    /** 更新用户基本信息（密码/手机/地址） */
    boolean updateUserInfo(User user);

    /** 充值：给用户余额增加 amount */
    boolean recharge(Integer id, BigDecimal amount);
}
