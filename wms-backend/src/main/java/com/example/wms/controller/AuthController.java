package com.example.wms.controller;

import com.example.wms.common.Result;
import com.example.wms.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * 认证控制器
 */
@RestController
@RequestMapping("/api/auth")
@CrossOrigin
public class AuthController {
    
    @Autowired
    private AuthService authService;
    
    /**
     * 用户登录
     */
    @PostMapping("/login")
    public Result<?> login(@RequestBody Map<String, String> params) {
        String username = params.get("username");
        String password = params.get("password");
        return authService.login(username, password);
    }
    
    /**
     * 用户退出
     */
    @PostMapping("/logout")
    public Result<?> logout() {
        return authService.logout();
    }
    
    /**
     * 获取用户信息
     */
    @GetMapping("/userInfo")
    public Result<?> getUserInfo() {
        return authService.getUserInfo();
    }
}