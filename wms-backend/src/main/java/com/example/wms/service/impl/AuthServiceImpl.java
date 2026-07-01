package com.example.wms.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.wms.common.Result;
import com.example.wms.entity.SysUser;
import com.example.wms.mapper.SysUserMapper;
import com.example.wms.service.AuthService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

/**
 * 认证服务实现类
 */
@Service
public class AuthServiceImpl implements AuthService {
    
    private final SysUserMapper sysUserMapper;
    
    public AuthServiceImpl(SysUserMapper sysUserMapper) {
        this.sysUserMapper = sysUserMapper;
    }
    
    @Override
    public Result<?> login(String username, String password) {
        // 查询用户
        LambdaQueryWrapper<SysUser> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SysUser::getUsername, username);
        SysUser user = sysUserMapper.selectOne(wrapper);
        
        if (user == null) {
            return Result.error("用户不存在");
        }
        
        // 验证密码（实际项目中应使用BCrypt等加密方式）
        if (!password.equals(user.getPassword())) {
            return Result.error("密码错误");
        }
        
        // 验证账号状态
        if (!"正常".equals(user.getStatus())) {
            return Result.error("账号已被禁用");
        }
        
        // 更新最后登录时间
        user.setLastLoginTime(LocalDateTime.now());
        sysUserMapper.updateById(user);
        
        // 返回用户信息（不包含密码）
        user.setPassword(null);
        return Result.success(user);
    }
    
    @Override
    public Result<?> logout() {
        return Result.success("退出成功");
    }
    
    @Override
    public Result<SysUser> getUserInfo() {
        // 从请求上下文获取当前用户ID，这里简化处理
        // 实际项目中应从Token或Session中获取
        return Result.success(null);
    }
}