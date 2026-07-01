package com.example.wms.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.wms.common.Result;
import com.example.wms.entity.Warehouse;

import java.util.Map;

/**
 * 仓库服务接口
 */
public interface WarehouseService extends IService<Warehouse> {
    
    /**
     * 分页查询仓库列表
     * @param params 查询参数
     * @return 仓库分页列表
     */
    Result<Page<Warehouse>> listPage(Map<String, Object> params);
    
    /**
     * 根据ID获取仓库详情
     * @param warehouseId 仓库ID
     * @return 仓库详情
     */
    Result<Warehouse> getWarehouseById(Integer warehouseId);
    
    /**
     * 创建仓库
     * @param warehouse 仓库信息
     * @return 创建结果
     */
    Result<?> create(Warehouse warehouse);
    
    /**
     * 更新仓库
     * @param warehouse 仓库信息
     * @return 更新结果
     */
    Result<?> update(Warehouse warehouse);
    
    /**
     * 删除仓库
     * @param warehouseId 仓库ID
     * @return 删除结果
     */
    Result<?> delete(Integer warehouseId);
    
    /**
     * 获取所有仓库列表
     * @return 仓库列表
     */
    Result<?> listAll();
}