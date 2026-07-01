package com.example.wms.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.wms.common.Result;
import com.example.wms.entity.CostParam;

/**
 * 成本参数服务接口
 */
public interface CostParamService extends IService<CostParam> {
    
    /**
     * 获取成本参数
     * @param productCode 产品图号
     * @return 成本参数
     */
    Result<CostParam> getByProductCode(String productCode);
    
    /**
     * 创建或更新成本参数
     * @param costParam 成本参数信息
     * @return 结果
     */
    Result<?> saveOrUpdateParam(CostParam costParam);
    
    /**
     * 删除成本参数
     * @param id 主键ID
     * @return 删除结果
     */
    Result<?> deleteById(Integer id);
}