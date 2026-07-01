package com.example.wms.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.wms.common.Result;
import com.example.wms.entity.WarehouseType;
import com.example.wms.service.WarehouseTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * 仓库类型控制器
 */
@RestController
@RequestMapping("/api/warehouseType")
@CrossOrigin
public class WarehouseTypeController {
    
    @Autowired
    private WarehouseTypeService warehouseTypeService;
    
    /**
     * 获取仓库类型列表
     */
    @GetMapping("/list")
    public Result<Page<WarehouseType>> list(@RequestParam Map<String, Object> params) {
        return warehouseTypeService.listPage(params);
    }
    
    /**
     * 获取仓库类型详情
     */
    @GetMapping("/{id}")
    public Result<WarehouseType> getById(@PathVariable Integer id) {
        return warehouseTypeService.getWarehouseTypeById(id);
    }
    
    /**
     * 创建仓库类型
     */
    @PostMapping
    public Result<?> create(@RequestBody WarehouseType warehouseType) {
        return warehouseTypeService.create(warehouseType);
    }
    
    /**
     * 更新仓库类型
     */
    @PutMapping("/{id}")
    public Result<?> update(@PathVariable Integer id, @RequestBody WarehouseType warehouseType) {
        warehouseType.setTypeId(id);
        return warehouseTypeService.update(warehouseType);
    }
    
    /**
     * 删除仓库类型
     */
    @DeleteMapping("/{id}")
    public Result<?> delete(@PathVariable Integer id) {
        return warehouseTypeService.delete(id);
    }
}