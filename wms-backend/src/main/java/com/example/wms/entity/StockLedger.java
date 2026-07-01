package com.example.wms.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 库存台账表
 */
@Data
@TableName("stock_ledger")
public class StockLedger implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    /**
     * 台账主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;
    
    /**
     * 所属仓库ID
     */
    private Integer warehouseId;
    
    /**
     * 产品图号
     */
    private String productCode;
    
    /**
     * 产品批次号
     */
    private String batchNo;
    
    /**
     * 当前库存数量
     */
    private Double stockNum;
    
    /**
     * 批次入库单价
     */
    private BigDecimal unitPrice;
    
    /**
     * 库存入库时间
     */
    private LocalDateTime stockTime;
    
    /**
     * 库存数据更新时间
     */
    private LocalDateTime updateTime;
}