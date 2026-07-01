package com.example.wms.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.wms.entity.StockWarnRecord;
import org.apache.ibatis.annotations.Mapper;

/**
 * 预警记录Mapper
 */
@Mapper
public interface StockWarnRecordMapper extends BaseMapper<StockWarnRecord> {
}