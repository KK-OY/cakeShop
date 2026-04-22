package com.hnkjzy.cakeshop.service;

import com.hnkjzy.cakeshop.entity.User;
import com.hnkjzy.cakeshop.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 用户业务实现类
 */
@Service
public class UserServiceImpl implements IUserService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public User login(String username, String password) {
        return userMapper.login(username, password);
    }

    @Override
    public boolean register(User user) {
        if (userMapper.findByUsername(user.getUsername()) != null) {
            return false; // 用户名已存在
        }
        user.setRole(0);
        user.setBalance(BigDecimal.ZERO);
        user.setCreateTime(new Date());
        return userMapper.insert(user) > 0;
    }

    @Override
    public User getUserById(Integer id) {
        return userMapper.findById(id);
    }

    @Override
    public boolean updateUserInfo(User user) {
        return userMapper.updateInfo(user) > 0;
    }

    @Override
    public boolean recharge(Integer id, BigDecimal amount) {
        return userMapper.addBalance(id, amount) > 0;
    }
}
