package com.example.wms.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.wms.common.Result;
import com.example.wms.entity.WarehouseType;

import java.util.Map;

/**
 * 仓库类型服务接口
 */
public interface WarehouseTypeService extends IService<WarehouseType> {
    
    /**
     * 分页查询仓库类型列表
     * @param params 查询参数
     * @return 仓库类型分页列表
     */
    Result<Page<WarehouseType>> listPage(Map<String, Object> params);
    
    /**
     * 根据ID获取仓库类型详情
     * @param typeId 类型ID
     * @return 仓库类型详情
     */
    Result<WarehouseType> getWarehouseTypeById(Integer typeId);
    
    /**
     * 创建仓库类型
     * @param warehouseType 仓库类型信息
     * @return 创建结果
     */
    Result<?> create(WarehouseType warehouseType);
    
    /**
     * 更新仓库类型
     * @param warehouseType 仓库类型信息
     * @return 更新结果
     */
    Result<?> update(WarehouseType warehouseType);
    
    /**
     * 删除仓库类型
     * @param typeId 类型ID
     * @return 删除结果
     */
    Result<?> delete(Integer typeId);
}