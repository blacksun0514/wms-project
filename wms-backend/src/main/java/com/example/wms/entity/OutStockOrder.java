package com.example.wms.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 出库单表
 */
@Data
@TableName("out_stock_order")
public class OutStockOrder implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    /**
     * 出库批次单号（唯一标识）
     */
    @TableId(value = "order_no")
    private String orderNo;
    
    /**
     * 出库仓库ID，关联仓库表
     */
    private Integer warehouseId;
    
    /**
     * 出库产品图号
     */
    private String productCode;
    
    /**
     * 出库数量，必须大于0
     */
    private Double num;
    
    /**
     * 出库单价
     */
    private BigDecimal price;
    
    /**
     * 出库对应入库批次号（FIFO匹配）
     */
    private String batchNo;
    
    /**
     * 出库类型（领料出库/销售出库）
     */
    private String outType;
    
    /**
     * 单据创建时间
     */
    private LocalDateTime createTime;
    
    /**
     * 单据更新时间
     */
    private LocalDateTime updateTime;
}