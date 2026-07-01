package com.example.wms.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.wms.entity.StockLedger;
import org.apache.ibatis.annotations.Mapper;

/**
 * 库存台账Mapper
 */
@Mapper
public interface StockLedgerMapper extends BaseMapper<StockLedger> {
}