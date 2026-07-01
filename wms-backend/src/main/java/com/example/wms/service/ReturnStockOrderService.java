package com.example.wms.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.wms.common.Result;
import com.example.wms.entity.ReturnStockOrder;

import java.util.Map;

/**
 * 退库单服务接口
 */
public interface ReturnStockOrderService extends IService<ReturnStockOrder> {
    
    /**
     * 分页查询退库单列表
     * @param params 查询参数
     * @return 退库单分页列表
     */
    Result<Page<ReturnStockOrder>> listPage(Map<String, Object> params);
    
    /**
     * 根据退库单号获取退库单详情
     * @param returnNo 退库单号
     * @return 退库单详情
     */
    Result<ReturnStockOrder> getByReturnNo(String returnNo);
    
    /**
     * 创建退库单
     * @param returnStockOrder 退库单信息
     * @return 创建结果
     */
    Result<?> create(ReturnStockOrder returnStockOrder);
    
    /**
     * 删除退库单
     * @param returnNo 退库单号
     * @return 删除结果
     */
    Result<?> delete(String returnNo);
}