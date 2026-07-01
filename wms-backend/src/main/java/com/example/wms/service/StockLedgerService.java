package com.example.wms.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.wms.common.Result;
import com.example.wms.entity.StockLedger;

import java.util.Map;

/**
 * 库存台账服务接口
 */
public interface StockLedgerService extends IService<StockLedger> {
    
    /**
     * 分页查询库存台账列表
     * @param params 查询参数
     * @return 库存台账分页列表
     */
    Result<Page<StockLedger>> listPage(Map<String, Object> params);
    
    /**
     * 根据仓库和产品获取库存
     * @param warehouseId 仓库ID
     * @param productCode 产品图号
     * @return 库存台账列表
     */
    Result<?> getByWarehouseAndProduct(Integer warehouseId, String productCode);
    
    /**
     * 获取库存统计
     * @return 库存统计
     */
    Result<?> getStatistics();
}