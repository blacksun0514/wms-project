package com.example.wms.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.wms.entity.ReturnStockOrder;
import org.apache.ibatis.annotations.Mapper;

/**
 * 退库单Mapper
 */
@Mapper
public interface ReturnStockOrderMapper extends BaseMapper<ReturnStockOrder> {
}