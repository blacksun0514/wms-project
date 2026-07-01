package com.example.wms.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.wms.common.Result;
import com.example.wms.entity.Location;
import com.example.wms.mapper.LocationMapper;
import com.example.wms.service.LocationService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * 货位服务实现类
 */
@Service
public class LocationServiceImpl extends ServiceImpl<LocationMapper, Location> implements LocationService {
    
    @Override
    public Result<Page<Location>> listPage(Map<String, Object> params) {
        int pageNum = Integer.parseInt(params.getOrDefault("pageNum", "1").toString());
        int pageSize = Integer.parseInt(params.getOrDefault("pageSize", "10").toString());
        
        Page<Location> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<Location> wrapper = new LambdaQueryWrapper<>();
        
        if (params.containsKey("warehouseId") && params.get("warehouseId") != null) {
            wrapper.eq(Location::getWarehouseId, params.get("warehouseId"));
        }
        if (params.containsKey("locName") && params.get("locName") != null) {
            wrapper.like(Location::getLocName, params.get("locName"));
        }
        
        Page<Location> result = this.page(page, wrapper);
        return Result.success(result);
    }
    
    @Override
    public Result<?> listByWarehouseId(Integer warehouseId) {
        LambdaQueryWrapper<Location> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Location::getWarehouseId, warehouseId);
        List<Location> list = this.list(wrapper);
        return Result.success(list);
    }
    
    @Override
    public Result<?> create(Location location) {
        this.save(location);
        return Result.success("创建成功");
    }
    
    @Override
    public Result<?> update(Location location) {
        this.updateById(location);
        return Result.success("更新成功");
    }
    
    @Override
    public Result<?> delete(Integer locId) {
        this.removeById(locId);
        return Result.success("删除成功");
    }
}