package com.example.wms.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.wms.common.Result;
import com.example.wms.entity.InStockOrder;

import java.util.Map;

/**
 * 入库单服务接口
 */
public interface InStockOrderService extends IService<InStockOrder> {
    
    /**
     * 分页查询入库单列表
     * @param params 查询参数
     * @return 入库单分页列表
     */
    Result<Page<InStockOrder>> listPage(Map<String, Object> params);
    
    /**
     * 根据单号获取入库单详情
     * @param orderNo 入库单号
     * @return 入库单详情
     */
    Result<InStockOrder> getByOrderNo(String orderNo);
    
    /**
     * 创建入库单
     * @param inStockOrder 入库单信息
     * @return 创建结果
     */
    Result<?> create(InStockOrder inStockOrder);
    
    /**
     * 更新入库单
     * @param inStockOrder 入库单信息
     * @return 更新结果
     */
    Result<?> update(InStockOrder inStockOrder);
    
    /**
     * 删除入库单
     * @param orderNo 入库单号
     * @return 删除结果
     */
    Result<?> delete(String orderNo);
    
    /**
     * 审核入库单
     * @param orderNo 入库单号
     * @return 审核结果
     */
    Result<?> approve(String orderNo);
    
    /**
     * 质检入库单
     * @param orderNo 入库单号
     * @param checkResult 质检结果
     * @return 质检结果
     */
    Result<?> check(String orderNo, String checkResult);
}