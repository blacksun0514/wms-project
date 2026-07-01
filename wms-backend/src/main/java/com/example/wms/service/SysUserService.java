package com.example.wms.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.wms.common.Result;
import com.example.wms.entity.SysUser;

import java.util.Map;

/**
 * 系统用户服务接口
 */
public interface SysUserService extends IService<SysUser> {
    
    /**
     * 分页查询用户列表
     * @param params 查询参数
     * @return 用户分页列表
     */
    Result<Page<SysUser>> listPage(Map<String, Object> params);
    
    /**
     * 根据ID获取用户详情
     * @param userId 用户ID
     * @return 用户详情
     */
    Result<SysUser> getUserById(Integer userId);
    
    /**
     * 创建用户
     * @param sysUser 用户信息
     * @return 创建结果
     */
    Result<?> create(SysUser sysUser);
    
    /**
     * 更新用户
     * @param sysUser 用户信息
     * @return 更新结果
     */
    Result<?> update(SysUser sysUser);
    
    /**
     * 删除用户
     * @param userId 用户ID
     * @return 删除结果
     */
    Result<?> delete(Integer userId);
    
    /**
     * 重置密码
     * @param userId 用户ID
     * @param password 新密码
     * @return 重置结果
     */
    Result<?> resetPassword(Integer userId, String password);
}