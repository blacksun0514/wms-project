package com.example.wms.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 成本参数表
 */
@Data
@TableName("cost_param")
public class CostParam implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;
    
    /**
     * 全局成本系数
     */
    private BigDecimal globalCoeff;
    
    /**
     * 产品图号
     */
    private String productCode;
    
    /**
     * 产品成本系数
     */
    private BigDecimal productCoeff;
}