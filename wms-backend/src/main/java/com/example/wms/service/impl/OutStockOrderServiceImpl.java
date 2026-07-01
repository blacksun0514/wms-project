package com.example.wms.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.wms.common.Result;
import com.example.wms.entity.OutStockOrder;
import com.example.wms.entity.StockLedger;
import com.example.wms.mapper.OutStockOrderMapper;
import com.example.wms.mapper.StockLedgerMapper;
import com.example.wms.service.OutStockOrderService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 出库单服务实现类
 */
@Service
public class OutStockOrderServiceImpl extends ServiceImpl<OutStockOrderMapper, OutStockOrder> implements OutStockOrderService {
    
    private final StockLedgerMapper stockLedgerMapper;
    
    public OutStockOrderServiceImpl(StockLedgerMapper stockLedgerMapper) {
        this.stockLedgerMapper = stockLedgerMapper;
    }
    
    @Override
    public Result<Page<OutStockOrder>> listPage(Map<String, Object> params) {
        int pageNum = Integer.parseInt(params.getOrDefault("pageNum", "1").toString());
        int pageSize = Integer.parseInt(params.getOrDefault("pageSize", "10").toString());
        
        Page<OutStockOrder> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<OutStockOrder> wrapper = new LambdaQueryWrapper<>();
        
        if (params.containsKey("orderNo") && params.get("orderNo") != null && !params.get("orderNo").toString().isEmpty()) {
            wrapper.like(OutStockOrder::getOrderNo, params.get("orderNo"));
        }
        if (params.containsKey("warehouseId") && params.get("warehouseId") != null && !params.get("warehouseId").toString().isEmpty()) {
            wrapper.eq(OutStockOrder::getWarehouseId, params.get("warehouseId"));
        }
        if (params.containsKey("productCode") && params.get("productCode") != null && !params.get("productCode").toString().isEmpty()) {
            wrapper.eq(OutStockOrder::getProductCode, params.get("productCode"));
        }
        
        wrapper.orderByDesc(OutStockOrder::getCreateTime);
        Page<OutStockOrder> result = this.page(page, wrapper);
        return Result.success(result);
    }
    
    @Override
    public Result<OutStockOrder> getByOrderNo(String orderNo) {
        OutStockOrder order = this.getById(orderNo);
        return Result.success(order);
    }
    
    @Override
    @Transactional
    public Result<?> create(OutStockOrder outStockOrder) {
        // 获取该仓库该产品的所有可用库存批次，FIFO排序
        LambdaQueryWrapper<StockLedger> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(StockLedger::getWarehouseId, outStockOrder.getWarehouseId())
               .eq(StockLedger::getProductCode, outStockOrder.getProductCode())
               .gt(StockLedger::getStockNum, 0)
               .orderByAsc(StockLedger::getStockTime);
        
        List<StockLedger> ledgerList = stockLedgerMapper.selectList(wrapper);
        if (ledgerList == null || ledgerList.isEmpty()) {
            return Result.error("该仓库中没有此产品的可用库存，请先入库");
        }
        
        // 计算总可用库存
        double totalAvailable = ledgerList.stream().mapToDouble(StockLedger::getStockNum).sum();
        if (totalAvailable < outStockOrder.getNum()) {
            return Result.error("库存不足：当前总库存为 " + totalAvailable + "，出库数量为 " + outStockOrder.getNum());
        }
        
        // FIFO多批次扣减
        double remaining = outStockOrder.getNum();
        List<String> batchNos = new ArrayList<>();
        for (StockLedger ledger : ledgerList) {
            if (remaining <= 0) break;
            double deduct = Math.min(ledger.getStockNum(), remaining);
            ledger.setStockNum(ledger.getStockNum() - deduct);
            ledger.setUpdateTime(LocalDateTime.now());
            stockLedgerMapper.updateById(ledger);
            batchNos.add(ledger.getBatchNo());
            remaining -= deduct;
        }
        
        // 生成出库单号
        String orderNo = generateOrderNo("CK");
        outStockOrder.setOrderNo(orderNo);
        outStockOrder.setBatchNo(String.join(",", batchNos));
        outStockOrder.setCreateTime(LocalDateTime.now());
        
        this.save(outStockOrder);
        
        return Result.success("创建成功");
    }
    
    @Override
    public Result<?> update(OutStockOrder outStockOrder) {
        outStockOrder.setUpdateTime(LocalDateTime.now());
        this.updateById(outStockOrder);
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
        OutStockOrder order = this.getById(orderNo);
        if (order == null) {
            return Result.error("出库单不存在");
        }
        
        order.setUpdateTime(LocalDateTime.now());
        this.updateById(order);
        
        return Result.success("审核成功");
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