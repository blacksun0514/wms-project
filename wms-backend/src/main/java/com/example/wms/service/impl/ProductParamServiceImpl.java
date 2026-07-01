package com.example.wms.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.wms.common.Result;
import com.example.wms.entity.ProductParam;
import com.example.wms.mapper.ProductParamMapper;
import com.example.wms.service.ProductParamService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * 产品参数服务实现类
 */
@Service
public class ProductParamServiceImpl extends ServiceImpl<ProductParamMapper, ProductParam> implements ProductParamService {
    
    @Override
    public Result<Page<ProductParam>> listPage(Map<String, Object> params) {
        int pageNum = Integer.parseInt(params.getOrDefault("pageNum", "1").toString());
        int pageSize = Integer.parseInt(params.getOrDefault("pageSize", "10").toString());
        
        Page<ProductParam> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<ProductParam> wrapper = new LambdaQueryWrapper<>();
        
        if (params.containsKey("productCode") && params.get("productCode") != null && !params.get("productCode").toString().isEmpty()) {
            wrapper.like(ProductParam::getProductCode, params.get("productCode"));
        }
        
        Page<ProductParam> result = this.page(page, wrapper);
        return Result.success(result);
    }
    
    @Override
    public Result<ProductParam> getByProductCode(String productCode) {
        ProductParam productParam = this.getById(productCode);
        return Result.success(productParam);
    }
    
    @Override
    public Result<?> create(ProductParam productParam) {
        this.save(productParam);
        return Result.success("创建成功");
    }
    
    @Override
    public Result<?> update(ProductParam productParam) {
        this.updateById(productParam);
        return Result.success("更新成功");
    }
    
    @Override
    public Result<?> delete(String productCode) {
        this.removeById(productCode);
        return Result.success("删除成功");
    }
    
    @Override
    public Result<?> listAll() {
        List<ProductParam> list = this.list();
        return Result.success(list);
    }
}