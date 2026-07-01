package com.example.wms.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.wms.common.Result;
import com.example.wms.entity.ReturnStockOrder;
import com.example.wms.service.ReturnStockOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * 退库单控制器
 */
@RestController
@RequestMapping("/api/return")
@CrossOrigin
public class ReturnController {
    
    @Autowired
    private ReturnStockOrderService returnStockOrderService;
    
    /**
     * 获取退库单列表
     */
    @GetMapping("/list")
    public Result<Page<ReturnStockOrder>> list(@RequestParam Map<String, Object> params) {
        return returnStockOrderService.listPage(params);
    }
    
    /**
     * 获取退库单详情
     */
    @GetMapping("/{returnNo}")
    public Result<ReturnStockOrder> getByReturnNo(@PathVariable String returnNo) {
        return returnStockOrderService.getByReturnNo(returnNo);
    }
    
    /**
     * 创建退库单
     */
    @PostMapping
    public Result<?> create(@RequestBody ReturnStockOrder returnStockOrder) {
        return returnStockOrderService.create(returnStockOrder);
    }
    
    /**
     * 删除退库单
     */
    @DeleteMapping("/{returnNo}")
    public Result<?> delete(@PathVariable String returnNo) {
        return returnStockOrderService.delete(returnNo);
    }
}