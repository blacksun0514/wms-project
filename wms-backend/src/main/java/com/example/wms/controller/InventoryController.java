package com.example.wms.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.wms.common.Result;
import com.example.wms.entity.StockLedger;
import com.example.wms.service.StockLedgerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * 库存台账控制器
 */
@RestController
@RequestMapping("/api/inventory")
@CrossOrigin
public class InventoryController {
    
    @Autowired
    private StockLedgerService stockLedgerService;
    
    /**
     * 获取库存列表
     */
    @GetMapping("/list")
    public Result<Page<StockLedger>> list(@RequestParam Map<String, Object> params) {
        return stockLedgerService.listPage(params);
    }
    
    /**
     * 根据仓库和产品获取库存
     */
    @GetMapping("/warehouse/{warehouseId}/product/{productCode}")
    public Result<?> getByWarehouseAndProduct(
            @PathVariable Integer warehouseId,
            @PathVariable String productCode) {
        return stockLedgerService.getByWarehouseAndProduct(warehouseId, productCode);
    }
    
    /**
     * 获取库存统计
     */
    @GetMapping("/statistics")
    public Result<?> getStatistics() {
        return stockLedgerService.getStatistics();
    }
}