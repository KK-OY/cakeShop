package com.hnkjzy.cakeshop.service;

import com.hnkjzy.cakeshop.entity.User;
import com.hnkjzy.cakeshop.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.Date;

// 已重构为 IUserService + UserServiceImpl，此类保留供参考（不再由 Spring 管理）
// @Service
public class UserService {
    @Autowired
    private UserMapper userMapper;

    public User login(String username, String password) {
        return userMapper.login(username, password);
    }

    public boolean register(User user) {
        if(userMapper.findByUsername(user.getUsername()) != null) {
            return false; // username exists
        }
        user.setRole(0);
        user.setBalance(BigDecimal.ZERO);
        user.setCreateTime(new Date());
        return userMapper.insert(user) > 0;
    }

    public User getUserById(Integer id) {
        return userMapper.findById(id);
    }

    public boolean updateUserInfo(User user) {
        return userMapper.updateInfo(user) > 0;
    }

    public boolean recharge(Integer id, BigDecimal amount) {
        return userMapper.addBalance(id, amount) > 0;
    }
}
