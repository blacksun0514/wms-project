package com.example.wms.service;

import com.example.wms.common.Result;
import com.example.wms.entity.SysUser;

/**
 * 认证服务接口
 */
public interface AuthService {
    
    /**
     * 用户登录
     * @param username 用户名
     * @param password 密码
     * @return 登录结果
     */
    Result<?> login(String username, String password);
    
    /**
     * 用户退出
     * @return 退出结果
     */
    Result<?> logout();
    
    /**
     * 获取当前用户信息
     * @return 用户信息
     */
    Result<SysUser> getUserInfo();
}