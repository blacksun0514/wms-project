package com.example.wms.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.wms.common.Result;
import com.example.wms.entity.Location;
import com.example.wms.service.LocationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * 货位控制器
 */
@RestController
@RequestMapping("/api/location")
@CrossOrigin
public class LocationController {
    
    @Autowired
    private LocationService locationService;
    
    /**
     * 获取货位列表
     */
    @GetMapping("/list")
    public Result<Page<Location>> list(@RequestParam Map<String, Object> params) {
        return locationService.listPage(params);
    }
    
    /**
     * 根据仓库ID获取货位列表
     */
    @GetMapping("/warehouse/{warehouseId}")
    public Result<?> listByWarehouseId(@PathVariable Integer warehouseId) {
        return locationService.listByWarehouseId(warehouseId);
    }
    
    /**
     * 创建货位
     */
    @PostMapping
    public Result<?> create(@RequestBody Location location) {
        return locationService.create(location);
    }
    
    /**
     * 更新货位
     */
    @PutMapping("/{id}")
    public Result<?> update(@PathVariable Integer id, @RequestBody Location location) {
        location.setLocId(id);
        return locationService.update(location);
    }
    
    /**
     * 删除货位
     */
    @DeleteMapping("/{id}")
    public Result<?> delete(@PathVariable Integer id) {
        return locationService.delete(id);
    }
}