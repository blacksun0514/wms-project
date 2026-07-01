package com.example.wms.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 仓库类型表
 */
@Data
@TableName("warehouse_type")
public class WarehouseType implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    /**
     * 类型ID
     */
    @TableId(value = "type_id", type = IdType.AUTO)
    private Integer typeId;
    
    /**
     * 仓库类型名称
     */
    private String typeName;
    
    /**
     * 备注
     */
    private String remark;
}