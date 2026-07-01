package com.example.wms.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.wms.common.Result;
import com.example.wms.entity.ReturnStockOrder;
import com.example.wms.entity.StockLedger;
import com.example.wms.mapper.ReturnStockOrderMapper;
import com.example.wms.mapper.StockLedgerMapper;
import com.example.wms.service.ReturnStockOrderService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;

/**
 * 退库单服务实现类
 */
@Service
public class ReturnStockOrderServiceImpl extends ServiceImpl<ReturnStockOrderMapper, ReturnStockOrder> implements ReturnStockOrderService {
    
    private final StockLedgerMapper stockLedgerMapper;
    
    public ReturnStockOrderServiceImpl(StockLedgerMapper stockLedgerMapper) {
        this.stockLedgerMapper = stockLedgerMapper;
    }
    
    @Override
    public Result<Page<ReturnStockOrder>> listPage(Map<String, Object> params) {
        int pageNum = Integer.parseInt(params.getOrDefault("pageNum", "1").toString());
        int pageSize = Integer.parseInt(params.getOrDefault("pageSize", "10").toString());
        
        Page<ReturnStockOrder> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<ReturnStockOrder> wrapper = new LambdaQueryWrapper<>();
        
        if (params.containsKey("returnNo") && params.get("returnNo") != null) {
            wrapper.like(ReturnStockOrder::getReturnNo, params.get("returnNo"));
        }
        if (params.containsKey("warehouseId") && params.get("warehouseId") != null) {
            wrapper.eq(ReturnStockOrder::getWarehouseId, params.get("warehouseId"));
        }
        if (params.containsKey("productCode") && params.get("productCode") != null) {
            wrapper.eq(ReturnStockOrder::getProductCode, params.get("productCode"));
        }
        
        wrapper.orderByDesc(ReturnStockOrder::getCreateTime);
        Page<ReturnStockOrder> result = this.page(page, wrapper);
        return Result.success(result);
    }
    
    @Override
    public Result<ReturnStockOrder> getByReturnNo(String returnNo) {
        ReturnStockOrder order = this.getById(returnNo);
        return Result.success(order);
    }
    
    @Override
    @Transactional
    public Result<?> create(ReturnStockOrder returnStockOrder) {
        // 生成退库单号
        String returnNo = generateReturnNo("TK");
        returnStockOrder.setReturnNo(returnNo);
        returnStockOrder.setCreateTime(LocalDateTime.now());
        returnStockOrder.setCheckResult("合格");
        
        // 如果质检合格，增加库存
        if ("合格".equals(returnStockOrder.getCheckResult())) {
            StockLedger ledger = new StockLedger();
            ledger.setWarehouseId(returnStockOrder.getWarehouseId());
            ledger.setProductCode(returnStockOrder.getProductCode());
            ledger.setBatchNo(returnStockOrder.getReturnNo());
            ledger.setStockNum(returnStockOrder.getNum());
            ledger.setStockTime(LocalDateTime.now());
            stockLedgerMapper.insert(ledger);
        }
        
        this.save(returnStockOrder);
        return Result.success("创建成功");
    }
    
    @Override
    public Result<?> delete(String returnNo) {
        this.removeById(returnNo);
        return Result.success("删除成功");
    }
    
    /**
     * 生成退库单号
     */
    private String generateReturnNo(String prefix) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
        String timestamp = LocalDateTime.now().format(formatter);
        int random = (int) (Math.random() * 1000);
        return prefix + timestamp + String.format("%03d", random);
    }
}