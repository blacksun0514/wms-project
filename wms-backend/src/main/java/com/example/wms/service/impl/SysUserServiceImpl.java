package com.example.wms.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.wms.common.Result;
import com.example.wms.entity.SysUser;
import com.example.wms.mapper.SysUserMapper;
import com.example.wms.service.SysUserService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * 系统用户服务实现类
 */
@Service
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper, SysUser> implements SysUserService {
    
    @Override
    public Result<Page<SysUser>> listPage(Map<String, Object> params) {
        int pageNum = Integer.parseInt(params.getOrDefault("pageNum", "1").toString());
        int pageSize = Integer.parseInt(params.getOrDefault("pageSize", "10").toString());
        
        Page<SysUser> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<SysUser> wrapper = new LambdaQueryWrapper<>();
        
        if (params.containsKey("username") && params.get("username") != null && !params.get("username").toString().isEmpty()) {
            wrapper.like(SysUser::getUsername, params.get("username"));
        }
        if (params.containsKey("roleType") && params.get("roleType") != null && !params.get("roleType").toString().isEmpty()) {
            wrapper.eq(SysUser::getRoleType, params.get("roleType"));
        }
        
        wrapper.orderByDesc(SysUser::getCreateTime);
        Page<SysUser> result = this.page(page, wrapper);
        
        // 清除密码
        result.getRecords().forEach(user -> user.setPassword(null));
        
        return Result.success(result);
    }
    
    @Override
    public Result<SysUser> getUserById(Integer userId) {
        SysUser user = this.getById(userId);
        if (user != null) {
            user.setPassword(null);
        }
        return Result.success(user);
    }
    
    @Override
    public Result<?> create(SysUser sysUser) {
        // 检查用户名是否已存在
        LambdaQueryWrapper<SysUser> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SysUser::getUsername, sysUser.getUsername());
        if (this.count(wrapper) > 0) {
            return Result.error("用户名已存在");
        }
        
        sysUser.setCreateTime(LocalDateTime.now());
        sysUser.setStatus("正常");
        this.save(sysUser);
        return Result.success("创建成功");
    }
    
    @Override
    public Result<?> update(SysUser sysUser) {
        sysUser.setPassword(null);
        this.updateById(sysUser);
        return Result.success("更新成功");
    }
    
    @Override
    public Result<?> delete(Integer userId) {
        this.removeById(userId);
        return Result.success("删除成功");
    }
    
    @Override
    public Result<?> resetPassword(Integer userId, String password) {
        SysUser user = new SysUser();
        user.setUserId(userId);
        user.setPassword(password);
        this.updateById(user);
        return Result.success("密码重置成功");
    }
}