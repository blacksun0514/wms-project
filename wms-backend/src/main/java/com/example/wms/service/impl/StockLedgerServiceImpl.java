package com.example.wms.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.wms.common.Result;
import com.example.wms.entity.StockLedger;
import com.example.wms.mapper.InStockOrderMapper;
import com.example.wms.mapper.OutStockOrderMapper;
import com.example.wms.mapper.StockLedgerMapper;
import com.example.wms.mapper.WarehouseMapper;
import com.example.wms.service.StockLedgerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 库存台账服务实现类
 */
@Service
public class StockLedgerServiceImpl extends ServiceImpl<StockLedgerMapper, StockLedger> implements StockLedgerService {

    @Autowired
    private WarehouseMapper warehouseMapper;

    @Autowired
    private InStockOrderMapper inStockOrderMapper;

    @Autowired
    private OutStockOrderMapper outStockOrderMapper;
    
    @Override
    public Result<Page<StockLedger>> listPage(Map<String, Object> params) {
        int pageNum = Integer.parseInt(params.getOrDefault("pageNum", "1").toString());
        int pageSize = Integer.parseInt(params.getOrDefault("pageSize", "10").toString());
        
        Page<StockLedger> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<StockLedger> wrapper = new LambdaQueryWrapper<>();
        
        if (params.containsKey("warehouseId") && params.get("warehouseId") != null && !params.get("warehouseId").toString().isEmpty()) {
            wrapper.eq(StockLedger::getWarehouseId, params.get("warehouseId"));
        }
        if (params.containsKey("productCode") && params.get("productCode") != null && !params.get("productCode").toString().isEmpty()) {
            wrapper.eq(StockLedger::getProductCode, params.get("productCode"));
        }
        if (params.containsKey("batchNo") && params.get("batchNo") != null && !params.get("batchNo").toString().isEmpty()) {
            wrapper.eq(StockLedger::getBatchNo, params.get("batchNo"));
        }
        
        wrapper.orderByDesc(StockLedger::getStockTime);
        Page<StockLedger> result = this.page(page, wrapper);
        return Result.success(result);
    }
    
    @Override
    public Result<?> getByWarehouseAndProduct(Integer warehouseId, String productCode) {
        LambdaQueryWrapper<StockLedger> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(StockLedger::getWarehouseId, warehouseId)
               .eq(StockLedger::getProductCode, productCode)
               .gt(StockLedger::getStockNum, 0);
        
        List<StockLedger> list = this.list(wrapper);
        
        // 计算总库存
        double totalStock = list.stream().mapToDouble(StockLedger::getStockNum).sum();
        
        Map<String, Object> result = new HashMap<>();
        result.put("list", list);
        result.put("totalStock", totalStock);
        
        return Result.success(result);
    }
    
    @Override
    public Result<?> getStatistics() {
        // 统计总库存数量
        List<StockLedger> allLedger = this.list();
        double totalInventory = allLedger.stream().mapToDouble(StockLedger::getStockNum).sum();
        
        // 今日入库数量
        LocalDateTime todayStart = LocalDateTime.of(LocalDate.now(), LocalTime.MIN);
        LocalDateTime todayEnd = LocalDateTime.of(LocalDate.now(), LocalTime.MAX);
        LambdaQueryWrapper<StockLedger> todayWrapper = new LambdaQueryWrapper<>();
        todayWrapper.between(StockLedger::getStockTime, todayStart, todayEnd);
        List<StockLedger> todayLedger = this.list(todayWrapper);
        double todayInbound = todayLedger.stream().mapToDouble(StockLedger::getStockNum).sum();
        
        // 仓库数量
        long warehouseCount = warehouseMapper.selectCount(null);
        
        // 今日出库数量
        LambdaQueryWrapper<com.example.wms.entity.OutStockOrder> outWrapper = new LambdaQueryWrapper<>();
        outWrapper.between(com.example.wms.entity.OutStockOrder::getCreateTime, todayStart, todayEnd);
        long todayOutbound = outStockOrderMapper.selectCount(outWrapper);
        
        Map<String, Object> statistics = new HashMap<>();
        statistics.put("totalInventory", totalInventory);
        statistics.put("todayInbound", todayInbound);
        statistics.put("todayOutbound", todayOutbound);
        statistics.put("warehouseCount", warehouseCount);
        
        return Result.success(statistics);
    }
}