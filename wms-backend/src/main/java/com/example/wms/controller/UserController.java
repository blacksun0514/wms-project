package com.example.wms.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.wms.common.Result;
import com.example.wms.entity.SysUser;
import com.example.wms.service.SysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * 用户控制器
 */
@RestController
@RequestMapping("/api/user")
@CrossOrigin
public class UserController {
    
    @Autowired
    private SysUserService sysUserService;
    
    /**
     * 获取用户列表
     */
    @GetMapping("/list")
    public Result<Page<SysUser>> list(@RequestParam Map<String, Object> params) {
        return sysUserService.listPage(params);
    }
    
    /**
     * 获取用户详情
     */
    @GetMapping("/{id}")
    public Result<SysUser> getById(@PathVariable Integer id) {
        return sysUserService.getUserById(id);
    }
    
    /**
     * 创建用户
     */
    @PostMapping
    public Result<?> create(@RequestBody SysUser sysUser) {
        return sysUserService.create(sysUser);
    }
    
    /**
     * 更新用户
     */
    @PutMapping("/{id}")
    public Result<?> update(@PathVariable Integer id, @RequestBody SysUser sysUser) {
        sysUser.setUserId(id);
        return sysUserService.update(sysUser);
    }
    
    /**
     * 删除用户
     */
    @DeleteMapping("/{id}")
    public Result<?> delete(@PathVariable Integer id) {
        return sysUserService.delete(id);
    }
    
    /**
     * 重置密码
     */
    @PostMapping("/{id}/resetPassword")
    public Result<?> resetPassword(@PathVariable Integer id, @RequestBody Map<String, String> params) {
        String password = params.get("password");
        return sysUserService.resetPassword(id, password);
    }
}