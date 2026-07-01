package com.example.wms.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.wms.common.Result;
import com.example.wms.entity.OutStockOrder;

import java.util.Map;

/**
 * 出库单服务接口
 */
public interface OutStockOrderService extends IService<OutStockOrder> {
    
    /**
     * 分页查询出库单列表
     * @param params 查询参数
     * @return 出库单分页列表
     */
    Result<Page<OutStockOrder>> listPage(Map<String, Object> params);
    
    /**
     * 根据单号获取出库单详情
     * @param orderNo 出库单号
     * @return 出库单详情
     */
    Result<OutStockOrder> getByOrderNo(String orderNo);
    
    /**
     * 创建出库单
     * @param outStockOrder 出库单信息
     * @return 创建结果
     */
    Result<?> create(OutStockOrder outStockOrder);
    
    /**
     * 更新出库单
     * @param outStockOrder 出库单信息
     * @return 更新结果
     */
    Result<?> update(OutStockOrder outStockOrder);
    
    /**
     * 删除出库单
     * @param orderNo 出库单号
     * @return 删除结果
     */
    Result<?> delete(String orderNo);
    
    /**
     * 审核出库单
     * @param orderNo 出库单号
     * @return 审核结果
     */
    Result<?> approve(String orderNo);
}