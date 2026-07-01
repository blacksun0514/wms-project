package com.example.wms.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.wms.common.Result;
import com.example.wms.entity.StockWarnRecord;
import com.example.wms.service.StockWarnRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * 预警控制器
 */
@RestController
@RequestMapping("/api/warn")
@CrossOrigin
public class WarnController {
    
    @Autowired
    private StockWarnRecordService stockWarnRecordService;
    
    /**
     * 获取预警列表
     */
    @GetMapping("/list")
    public Result<Page<StockWarnRecord>> list(@RequestParam Map<String, Object> params) {
        return stockWarnRecordService.listPage(params);
    }
    
    /**
     * 创建预警记录
     */
    @PostMapping
    public Result<?> create(@RequestBody StockWarnRecord stockWarnRecord) {
        return stockWarnRecordService.create(stockWarnRecord);
    }
    
    /**
     * 处理预警
     */
    @PostMapping("/{warnId}/handle")
    public Result<?> handle(@PathVariable Integer warnId) {
        return stockWarnRecordService.handle(warnId);
    }
    
    /**
     * 获取未处理预警数量
     */
    @GetMapping("/unhandle/count")
    public Result<?> getUnhandleCount() {
        return stockWarnRecordService.getUnhandleCount();
    }
}