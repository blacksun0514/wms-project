package com.example.wms.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.wms.common.Result;
import com.example.wms.entity.WarehouseType;
import com.example.wms.mapper.WarehouseTypeMapper;
import com.example.wms.service.WarehouseTypeService;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * 仓库类型服务实现类
 */
@Service
public class WarehouseTypeServiceImpl extends ServiceImpl<WarehouseTypeMapper, WarehouseType> implements WarehouseTypeService {
    
    @Override
    public Result<Page<WarehouseType>> listPage(Map<String, Object> params) {
        int pageNum = Integer.parseInt(params.getOrDefault("pageNum", "1").toString());
        int pageSize = Integer.parseInt(params.getOrDefault("pageSize", "10").toString());
        
        Page<WarehouseType> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<WarehouseType> wrapper = new LambdaQueryWrapper<>();
        
        if (params.containsKey("typeName") && params.get("typeName") != null) {
            wrapper.like(WarehouseType::getTypeName, params.get("typeName"));
        }
        
        Page<WarehouseType> result = this.page(page, wrapper);
        return Result.success(result);
    }
    
    @Override
    public Result<WarehouseType> getWarehouseTypeById(Integer typeId) {
        WarehouseType warehouseType = this.getById(typeId);
        return Result.success(warehouseType);
    }
    
    @Override
    public Result<?> create(WarehouseType warehouseType) {
        this.save(warehouseType);
        return Result.success("创建成功");
    }
    
    @Override
    public Result<?> update(WarehouseType warehouseType) {
        this.updateById(warehouseType);
        return Result.success("更新成功");
    }
    
    @Override
    public Result<?> delete(Integer typeId) {
        this.removeById(typeId);
        return Result.success("删除成功");
    }
}