package com.example.wms.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.wms.common.Result;
import com.example.wms.entity.InStockOrder;
import com.example.wms.service.InStockOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * 入库单控制器
 */
@RestController
@RequestMapping("/api/inbound")
@CrossOrigin
public class InboundController {
    
    @Autowired
    private InStockOrderService inStockOrderService;
    
    /**
     * 获取入库单列表
     */
    @GetMapping("/list")
    public Result<Page<InStockOrder>> list(@RequestParam Map<String, Object> params) {
        return inStockOrderService.listPage(params);
    }
    
    /**
     * 获取入库单详情
     */
    @GetMapping("/{orderNo}")
    public Result<InStockOrder> getByOrderNo(@PathVariable String orderNo) {
        return inStockOrderService.getByOrderNo(orderNo);
    }
    
    /**
     * 创建入库单
     */
    @PostMapping
    public Result<?> create(@RequestBody InStockOrder inStockOrder) {
        return inStockOrderService.create(inStockOrder);
    }
    
    /**
     * 更新入库单
     */
    @PutMapping("/{orderNo}")
    public Result<?> update(@PathVariable String orderNo, @RequestBody InStockOrder inStockOrder) {
        inStockOrder.setOrderNo(orderNo);
        return inStockOrderService.update(inStockOrder);
    }
    
    /**
     * 删除入库单
     */
    @DeleteMapping("/{orderNo}")
    public Result<?> delete(@PathVariable String orderNo) {
        return inStockOrderService.delete(orderNo);
    }
    
    /**
     * 审核入库单
     */
    @PostMapping("/{orderNo}/approve")
    public Result<?> approve(@PathVariable String orderNo) {
        return inStockOrderService.approve(orderNo);
    }
    
    /**
     * 质检入库单
     */
    @PostMapping("/{orderNo}/check")
    public Result<?> check(@PathVariable String orderNo, @RequestParam String checkResult) {
        return inStockOrderService.check(orderNo, checkResult);
    }
}