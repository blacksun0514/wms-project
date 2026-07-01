package com.example.wms.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.wms.common.Result;
import com.example.wms.entity.OutStockOrder;
import com.example.wms.service.OutStockOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * 出库单控制器
 */
@RestController
@RequestMapping("/api/outbound")
@CrossOrigin
public class OutboundController {
    
    @Autowired
    private OutStockOrderService outStockOrderService;
    
    /**
     * 获取出库单列表
     */
    @GetMapping("/list")
    public Result<Page<OutStockOrder>> list(@RequestParam Map<String, Object> params) {
        return outStockOrderService.listPage(params);
    }
    
    /**
     * 获取出库单详情
     */
    @GetMapping("/{orderNo}")
    public Result<OutStockOrder> getByOrderNo(@PathVariable String orderNo) {
        return outStockOrderService.getByOrderNo(orderNo);
    }
    
    /**
     * 创建出库单
     */
    @PostMapping
    public Result<?> create(@RequestBody OutStockOrder outStockOrder) {
        return outStockOrderService.create(outStockOrder);
    }
    
    /**
     * 更新出库单
     */
    @PutMapping("/{orderNo}")
    public Result<?> update(@PathVariable String orderNo, @RequestBody OutStockOrder outStockOrder) {
        outStockOrder.setOrderNo(orderNo);
        return outStockOrderService.update(outStockOrder);
    }
    
    /**
     * 删除出库单
     */
    @DeleteMapping("/{orderNo}")
    public Result<?> delete(@PathVariable String orderNo) {
        return outStockOrderService.delete(orderNo);
    }
    
    /**
     * 审核出库单
     */
    @PostMapping("/{orderNo}/approve")
    public Result<?> approve(@PathVariable String orderNo) {
        return outStockOrderService.approve(orderNo);
    }
}