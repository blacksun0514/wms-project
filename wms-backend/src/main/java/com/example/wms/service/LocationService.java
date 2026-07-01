package com.example.wms.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.wms.common.Result;
import com.example.wms.entity.Location;

import java.util.Map;

/**
 * 货位服务接口
 */
public interface LocationService extends IService<Location> {
    
    /**
     * 分页查询货位列表
     * @param params 查询参数
     * @return 货位分页列表
     */
    Result<Page<Location>> listPage(Map<String, Object> params);
    
    /**
     * 根据仓库ID获取货位列表
     * @param warehouseId 仓库ID
     * @return 货位列表
     */
    Result<?> listByWarehouseId(Integer warehouseId);
    
    /**
     * 创建货位
     * @param location 货位信息
     * @return 创建结果
     */
    Result<?> create(Location location);
    
    /**
     * 更新货位
     * @param location 货位信息
     * @return 更新结果
     */
    Result<?> update(Location location);
    
    /**
     * 删除货位
     * @param locId 货位ID
     * @return 删除结果
     */
    Result<?> delete(Integer locId);
}