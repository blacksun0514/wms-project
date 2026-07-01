package com.example.wms.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

/**
 * 产品库存参数表
 */
@Data
@TableName("product_param")
public class ProductParam implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    /**
     * 产品图号
     */
    @TableId(value = "product_code")
    private String productCode;
    
    /**
     * 最低库存（低储）
     */
    private Double minStock;
    
    /**
     * 最高库存（高储）
     */
    private Double maxStock;
    
    /**
     * 最大存储天数
     */
    private Integer storeDeadline;
}