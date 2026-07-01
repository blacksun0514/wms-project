package com.example.wms.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 退库单表
 */
@Data
@TableName("return_stock_order")
public class ReturnStockOrder implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    /**
     * 退库单号，唯一标识
     */
    @TableId(value = "return_no")
    private String returnNo;
    
    /**
     * 退库目标仓库ID
     */
    private Integer warehouseId;
    
    /**
     * 退库产品图号
     */
    private String productCode;
    
    /**
     * 退库数量，大于0
     */
    private Double num;
    
    /**
     * 关联原始出库单号
     */
    private String originOrderNo;
    
    /**
     * 退库类型（车间退库/销售退库）
     */
    private String returnType;
    
    /**
     * 退库质检结果
     */
    private String checkResult;
    
    /**
     * 退库单创建时间
     */
    private LocalDateTime createTime;
}