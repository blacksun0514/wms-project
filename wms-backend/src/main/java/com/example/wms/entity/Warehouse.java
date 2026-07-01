package com.example.wms.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

/**
 * 仓库信息表
 */
@Data
@TableName("warehouse")
public class Warehouse implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    /**
     * 仓库ID
     */
    @TableId(value = "warehouse_id", type = IdType.AUTO)
    private Integer warehouseId;
    
    /**
     * 仓库名称
     */
    private String warehouseName;
    
    /**
     * 关联仓库类型ID
     */
    private Integer typeId;
    
    /**
     * 仓库最大存储量
     */
    private Double maxCapacity;
}