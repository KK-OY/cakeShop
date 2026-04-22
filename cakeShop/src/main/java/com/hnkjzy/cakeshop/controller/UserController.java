package com.hnkjzy.cakeshop.controller;

import com.hnkjzy.cakeshop.entity.Result;
import com.hnkjzy.cakeshop.entity.User;
import com.hnkjzy.cakeshop.service.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UserController {
    @Autowired
    private IUserService userService;

    @PostMapping("/login")
    public Result<User> login(@RequestBody User user) {
        User loginUser = userService.login(user.getUsername(), user.getPassword());
        if (loginUser != null) {
            loginUser.setPassword(null); // hide password
            return Result.success(loginUser);
        }
        return Result.error("用户名或密码错误");
    }

    @PostMapping("/register")
    public Result<String> register(@RequestBody User user) {
        if (userService.register(user)) {
            return Result.success("注册成功");
        }
        return Result.error("注册失败，用户名不可用");
    }

    @GetMapping("/{id}")
    public Result<User> getUserInfo(@PathVariable Integer id) {
        User user = userService.getUserById(id);
        if (user != null) {
            user.setPassword(null); 
            return Result.success(user);
        }
        return Result.error("用户存在异常");
    }

    @PutMapping("/update")
    public Result<String> updateUserInfo(@RequestBody User user) {
        if (userService.updateUserInfo(user)) {
            return Result.success("修改成功");
        }
        return Result.error("修改失败");
    }

    @PostMapping("/recharge")
    public Result<String> recharge(@RequestBody Map<String, Object> payload) {
        Integer id = (Integer) payload.get("id");
        BigDecimal amount = new BigDecimal(payload.get("amount").toString());
        if (userService.recharge(id, amount)) {
            return Result.success("充值成功");
        }
        return Result.error("充值失败");
    }
}
