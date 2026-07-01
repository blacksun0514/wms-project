package com.example.wms.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 入库单表
 */
@Data
@TableName("in_stock_order")
public class InStockOrder implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    /**
     * 入库批次单号
     */
    @TableId(value = "order_no")
    private String orderNo;
    
    /**
     * 仓库ID
     */
    private Integer warehouseId;
    
    /**
     * 产品图号
     */
    private String productCode;
    
    /**
     * 入库数量
     */
    private Double num;
    
    /**
     * 入库单价
     */
    private BigDecimal price;
    
    /**
     * 质检结果
     */
    private String checkResult;
    
    /**
     * 入库状态
     */
    private String status;
    
    /**
     * 创建时间
     */
    private LocalDateTime createTime;
}