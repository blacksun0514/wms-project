package com.example.wms.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.wms.common.Result;
import com.example.wms.entity.InStockOrder;
import com.example.wms.entity.StockLedger;
import com.example.wms.mapper.InStockOrderMapper;
import com.example.wms.mapper.StockLedgerMapper;
import com.example.wms.service.InStockOrderService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;

/**
 * 入库单服务实现类
 */
@Service
public class InStockOrderServiceImpl extends ServiceImpl<InStockOrderMapper, InStockOrder> implements InStockOrderService {
    
    private final StockLedgerMapper stockLedgerMapper;
    
    public InStockOrderServiceImpl(StockLedgerMapper stockLedgerMapper) {
        this.stockLedgerMapper = stockLedgerMapper;
    }
    
    @Override
    public Result<Page<InStockOrder>> listPage(Map<String, Object> params) {
        int pageNum = Integer.parseInt(params.getOrDefault("pageNum", "1").toString());
        int pageSize = Integer.parseInt(params.getOrDefault("pageSize", "10").toString());
        
        Page<InStockOrder> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<InStockOrder> wrapper = new LambdaQueryWrapper<>();
        
        if (params.containsKey("orderNo") && params.get("orderNo") != null && !params.get("orderNo").toString().isEmpty()) {
            wrapper.like(InStockOrder::getOrderNo, params.get("orderNo"));
        }
        if (params.containsKey("warehouseId") && params.get("warehouseId") != null && !params.get("warehouseId").toString().isEmpty()) {
            wrapper.eq(InStockOrder::getWarehouseId, params.get("warehouseId"));
        }
        if (params.containsKey("status") && params.get("status") != null && !params.get("status").toString().isEmpty()) {
            wrapper.eq(InStockOrder::getStatus, params.get("status"));
        }
        if (params.containsKey("productCode") && params.get("productCode") != null && !params.get("productCode").toString().isEmpty()) {
            wrapper.eq(InStockOrder::getProductCode, params.get("productCode"));
        }
        
        wrapper.orderByDesc(InStockOrder::getCreateTime);
        Page<InStockOrder> result = this.page(page, wrapper);
        return Result.success(result);
    }
    
    @Override
    public Result<InStockOrder> getByOrderNo(String orderNo) {
        InStockOrder order = this.getById(orderNo);
        return Result.success(order);
    }
    
    @Override
    @Transactional
    public Result<?> create(InStockOrder inStockOrder) {
        // 生成入库单号
        String orderNo = generateOrderNo("RK");
        inStockOrder.setOrderNo(orderNo);
        inStockOrder.setStatus("已入库");
        inStockOrder.setCheckResult("合格");
        inStockOrder.setCreateTime(LocalDateTime.now());
        
        this.save(inStockOrder);
        
        // 同步生成库存台账
        StockLedger ledger = new StockLedger();
        ledger.setWarehouseId(inStockOrder.getWarehouseId());
        ledger.setProductCode(inStockOrder.getProductCode());
        ledger.setBatchNo(orderNo);
        ledger.setStockNum(inStockOrder.getNum());
        ledger.setUnitPrice(inStockOrder.getPrice());
        ledger.setStockTime(LocalDateTime.now());
        stockLedgerMapper.insert(ledger);
        
        return Result.success("创建成功");
    }
    
    @Override
    public Result<?> update(InStockOrder inStockOrder) {
        this.updateById(inStockOrder);
        return Result.success("更新成功");
    }
    
    @Override
    public Result<?> delete(String orderNo) {
        this.removeById(orderNo);
        return Result.success("删除成功");
    }
    
    @Override
    @Transactional
    public Result<?> approve(String orderNo) {
        InStockOrder order = this.getById(orderNo);
        if (order == null) {
            return Result.error("入库单不存在");
        }
        
        // 审核通过，更新状态
        order.setStatus("已审核");
        this.updateById(order);
        
        // 生成库存台账
        LambdaQueryWrapper<StockLedger> checkWrapper = new LambdaQueryWrapper<>();
        checkWrapper.eq(StockLedger::getBatchNo, orderNo);
        if (stockLedgerMapper.selectCount(checkWrapper) == 0) {
            StockLedger ledger = new StockLedger();
            ledger.setWarehouseId(order.getWarehouseId());
            ledger.setProductCode(order.getProductCode());
            ledger.setBatchNo(orderNo);
            ledger.setStockNum(order.getNum());
            ledger.setUnitPrice(order.getPrice());
            ledger.setStockTime(LocalDateTime.now());
            stockLedgerMapper.insert(ledger);
        }
        
        return Result.success("审核成功");
    }
    
    @Override
    public Result<?> check(String orderNo, String checkResult) {
        InStockOrder order = this.getById(orderNo);
        if (order == null) {
            return Result.error("入库单不存在");
        }
        
        order.setCheckResult(checkResult);
        this.updateById(order);
        return Result.success("质检完成");
    }
    
    /**
     * 生成订单号
     */
    private String generateOrderNo(String prefix) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
        String timestamp = LocalDateTime.now().format(formatter);
        int random = (int) (Math.random() * 1000);
        return prefix + timestamp + String.format("%03d", random);
    }
}