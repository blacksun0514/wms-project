package com.example.wms.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.wms.common.Result;
import com.example.wms.entity.ProductParam;

import java.util.Map;

/**
 * 产品参数服务接口
 */
public interface ProductParamService extends IService<ProductParam> {
    
    /**
     * 分页查询产品参数列表
     * @param params 查询参数
     * @return 产品参数分页列表
     */
    Result<Page<ProductParam>> listPage(Map<String, Object> params);
    
    /**
     * 根据产品图号获取产品参数
     * @param productCode 产品图号
     * @return 产品参数
     */
    Result<ProductParam> getByProductCode(String productCode);
    
    /**
     * 创建产品参数
     * @param productParam 产品参数信息
     * @return 创建结果
     */
    Result<?> create(ProductParam productParam);
    
    /**
     * 更新产品参数
     * @param productParam 产品参数信息
     * @return 更新结果
     */
    Result<?> update(ProductParam productParam);
    
    /**
     * 删除产品参数
     * @param productCode 产品图号
     * @return 删除结果
     */
    Result<?> delete(String productCode);
    
    /**
     * 获取所有产品列表
     * @return 产品列表
     */
    Result<?> listAll();
}