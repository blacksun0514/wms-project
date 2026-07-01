package com.example.wms.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.wms.common.Result;
import com.example.wms.entity.Warehouse;
import com.example.wms.service.WarehouseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * 仓库控制器
 */
@RestController
@RequestMapping("/api/warehouse")
@CrossOrigin
public class WarehouseController {
    
    @Autowired
    private WarehouseService warehouseService;
    
    /**
     * 获取仓库列表
     */
    @GetMapping("/list")
    public Result<Page<Warehouse>> list(@RequestParam Map<String, Object> params) {
        return warehouseService.listPage(params);
    }
    
    /**
     * 获取所有仓库（下拉框用）
     */
    @GetMapping("/all")
    public Result<?> listAll() {
        return warehouseService.listAll();
    }
    
    /**
     * 获取仓库详情
     */
    @GetMapping("/{id}")
    public Result<Warehouse> getById(@PathVariable Integer id) {
        return warehouseService.getWarehouseById(id);
    }
    
    /**
     * 创建仓库
     */
    @PostMapping
    public Result<?> create(@RequestBody Warehouse warehouse) {
        return warehouseService.create(warehouse);
    }
    
    /**
     * 更新仓库
     */
    @PutMapping("/{id}")
    public Result<?> update(@PathVariable Integer id, @RequestBody Warehouse warehouse) {
        warehouse.setWarehouseId(id);
        return warehouseService.update(warehouse);
    }
    
    /**
     * 删除仓库
     */
    @DeleteMapping("/{id}")
    public Result<?> delete(@PathVariable Integer id) {
        return warehouseService.delete(id);
    }
}