package com.example.wms.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

/**
 * 货位表
 */
@Data
@TableName("location")
public class Location implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    /**
     * 货位ID
     */
    @TableId(value = "loc_id", type = IdType.AUTO)
    private Integer locId;
    
    /**
     * 所属仓库ID
     */
    private Integer warehouseId;
    
    /**
     * 货位名称
     */
    private String locName;
    
    /**
     * 货位最大存储量
     */
    private Double singleMaxNum;
    
    /**
     * 区域类型
     */
    private String areaType;
}