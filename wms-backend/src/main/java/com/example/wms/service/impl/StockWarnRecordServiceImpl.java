package com.example.wms.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.wms.common.Result;
import com.example.wms.entity.StockWarnRecord;
import com.example.wms.mapper.StockWarnRecordMapper;
import com.example.wms.service.StockWarnRecordService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * 预警记录服务实现类
 */
@Service
public class StockWarnRecordServiceImpl extends ServiceImpl<StockWarnRecordMapper, StockWarnRecord> implements StockWarnRecordService {
    
    @Override
    public Result<Page<StockWarnRecord>> listPage(Map<String, Object> params) {
        int pageNum = Integer.parseInt(params.getOrDefault("pageNum", "1").toString());
        int pageSize = Integer.parseInt(params.getOrDefault("pageSize", "10").toString());
        
        Page<StockWarnRecord> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<StockWarnRecord> wrapper = new LambdaQueryWrapper<>();
        
        if (params.containsKey("productCode") && params.get("productCode") != null) {
            wrapper.eq(StockWarnRecord::getProductCode, params.get("productCode"));
        }
        if (params.containsKey("warehouseId") && params.get("warehouseId") != null) {
            wrapper.eq(StockWarnRecord::getWarehouseId, params.get("warehouseId"));
        }
        if (params.containsKey("warnType") && params.get("warnType") != null) {
            wrapper.eq(StockWarnRecord::getWarnType, params.get("warnType"));
        }
        if (params.containsKey("warnStatus") && params.get("warnStatus") != null) {
            wrapper.eq(StockWarnRecord::getWarnStatus, params.get("warnStatus"));
        }
        
        wrapper.orderByDesc(StockWarnRecord::getCreateTime);
        Page<StockWarnRecord> result = this.page(page, wrapper);
        return Result.success(result);
    }
    
    @Override
    public Result<?> create(StockWarnRecord stockWarnRecord) {
        stockWarnRecord.setCreateTime(LocalDateTime.now());
        stockWarnRecord.setWarnStatus("未处理");
        this.save(stockWarnRecord);
        return Result.success("创建成功");
    }
    
    @Override
    public Result<?> handle(Integer warnId) {
        StockWarnRecord record = this.getById(warnId);
        if (record != null) {
            record.setWarnStatus("已处理");
            record.setHandleTime(LocalDateTime.now());
            this.updateById(record);
        }
        return Result.success("处理成功");
    }
    
    @Override
    public Result<?> getUnhandleCount() {
        LambdaQueryWrapper<StockWarnRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(StockWarnRecord::getWarnStatus, "未处理");
        long count = this.count(wrapper);
        return Result.success(count);
    }
}