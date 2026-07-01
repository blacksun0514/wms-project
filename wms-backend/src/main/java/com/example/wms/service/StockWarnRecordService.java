package com.example.wms.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.wms.common.Result;
import com.example.wms.entity.StockWarnRecord;

import java.util.Map;

/**
 * 预警记录服务接口
 */
public interface StockWarnRecordService extends IService<StockWarnRecord> {
    
    /**
     * 分页查询预警记录列表
     * @param params 查询参数
     * @return 预警记录分页列表
     */
    Result<Page<StockWarnRecord>> listPage(Map<String, Object> params);
    
    /**
     * 创建预警记录
     * @param stockWarnRecord 预警记录
     * @return 创建结果
     */
    Result<?> create(StockWarnRecord stockWarnRecord);
    
    /**
     * 处理预警
     * @param warnId 预警ID
     * @return 处理结果
     */
    Result<?> handle(Integer warnId);
    
    /**
     * 获取未处理预警数量
     * @return 未处理预警数量
     */
    Result<?> getUnhandleCount();
}