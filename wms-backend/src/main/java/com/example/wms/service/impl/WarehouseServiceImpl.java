package com.example.wms.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.wms.common.Result;
import com.example.wms.entity.Warehouse;
import com.example.wms.mapper.WarehouseMapper;
import com.example.wms.service.WarehouseService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * 仓库服务实现类
 */
@Service
public class WarehouseServiceImpl extends ServiceImpl<WarehouseMapper, Warehouse> implements WarehouseService {
    
    @Override
    public Result<Page<Warehouse>> listPage(Map<String, Object> params) {
        int pageNum = Integer.parseInt(params.getOrDefault("pageNum", "1").toString());
        int pageSize = Integer.parseInt(params.getOrDefault("pageSize", "10").toString());
        
        Page<Warehouse> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<Warehouse> wrapper = new LambdaQueryWrapper<>();
        
        if (params.containsKey("warehouseName") && params.get("warehouseName") != null && !params.get("warehouseName").toString().isEmpty()) {
            wrapper.like(Warehouse::getWarehouseName, params.get("warehouseName"));
        }
        if (params.containsKey("typeId") && params.get("typeId") != null && !params.get("typeId").toString().isEmpty()) {
            wrapper.eq(Warehouse::getTypeId, params.get("typeId"));
        }
        
        wrapper.orderByDesc(Warehouse::getWarehouseId);
        Page<Warehouse> result = this.page(page, wrapper);
        return Result.success(result);
    }
    
    @Override
    public Result<Warehouse> getWarehouseById(Integer warehouseId) {
        Warehouse warehouse = this.getById(warehouseId);
        return Result.success(warehouse);
    }
    
    @Override
    public Result<?> create(Warehouse warehouse) {
        this.save(warehouse);
        return Result.success("创建成功");
    }
    
    @Override
    public Result<?> update(Warehouse warehouse) {
        this.updateById(warehouse);
        return Result.success("更新成功");
    }
    
    @Override
    public Result<?> delete(Integer warehouseId) {
        this.removeById(warehouseId);
        return Result.success("删除成功");
    }
    
    @Override
    public Result<?> listAll() {
        List<Warehouse> list = this.list();
        return Result.success(list);
    }
}