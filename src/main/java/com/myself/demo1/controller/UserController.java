package com.myself.demo1.controller;


import com.myself.demo1.common.Result;
import com.myself.demo1.entity.User;
import com.myself.demo1.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // 注册接口
    @PostMapping("/register")
    public Result<?> register(@RequestParam String username,
                              @RequestParam String password) {

        boolean success = userService.register(username, password);
        if (success) {
            return Result.success("注册成功");
        } else {
            return Result.fail("用户已存在!注册失败");
        }
    }

    // 登录接口
    @PostMapping("/login")
    public Result<?> login(@RequestParam String username,
                           @RequestParam String password) {

        User user = userService.login(username, password);
        if (user == null) {
            return Result.fail("账号/密码错误");
        }

        return Result.success("登录成功", user);
    }
}
