package com.example.wms.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 预警记录表
 */
@Data
@TableName("stock_warn_record")
public class StockWarnRecord implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    /**
     * 预警记录主键ID
     */
    @TableId(value = "warn_id", type = IdType.AUTO)
    private Integer warnId;
    
    /**
     * 预警产品图号
     */
    private String productCode;
    
    /**
     * 预警所属仓库ID
     */
    private Integer warehouseId;
    
    /**
     * 预警类型（低储预警/超储预警/超期预警）
     */
    private String warnType;
    
    /**
     * 当前预警库存数量
     */
    private Double stockNum;
    
    /**
     * 预警状态（未处理/已处理）
     */
    private String warnStatus;
    
    /**
     * 预警生成时间
     */
    private LocalDateTime createTime;
    
    /**
     * 预警处理完成时间
     */
    private LocalDateTime handleTime;
}