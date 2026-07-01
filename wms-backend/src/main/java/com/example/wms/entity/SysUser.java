package com.example.wms.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 系统用户表
 */
@Data
@TableName("sys_user")
public class SysUser implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    /**
     * 用户唯一ID
     */
    @TableId(value = "user_id", type = IdType.AUTO)
    private Integer userId;
    
    /**
     * 登录账号，唯一
     */
    private String username;
    
    /**
     * 登录密码（加密存储）
     */
    private String password;
    
    /**
     * 用户真实姓名
     */
    private String realName;
    
    /**
     * 用户角色（仓库管理员/数据管理员/仓库经理）
     */
    private String roleType;
    
    /**
     * 联系电话
     */
    private String phone;
    
    /**
     * 账号状态（正常/禁用）
     */
    private String status;
    
    /**
     * 账号创建时间
     */
    private LocalDateTime createTime;
    
    /**
     * 最后登录时间
     */
    private LocalDateTime lastLoginTime;
}