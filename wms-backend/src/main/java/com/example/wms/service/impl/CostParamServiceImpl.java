package com.example.wms.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.wms.common.Result;
import com.example.wms.entity.CostParam;
import com.example.wms.mapper.CostParamMapper;
import com.example.wms.service.CostParamService;
import org.springframework.stereotype.Service;

/**
 * 成本参数服务实现类
 */
@Service
public class CostParamServiceImpl extends ServiceImpl<CostParamMapper, CostParam> implements CostParamService {
    
    @Override
    public Result<CostParam> getByProductCode(String productCode) {
        LambdaQueryWrapper<CostParam> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(CostParam::getProductCode, productCode);
        CostParam costParam = this.getOne(wrapper);
        return Result.success(costParam);
    }
    
    @Override
    public Result<?> saveOrUpdateParam(CostParam costParam) {
        LambdaQueryWrapper<CostParam> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(CostParam::getProductCode, costParam.getProductCode());
        if (this.count(wrapper) > 0) {
            this.update(costParam, wrapper);
        } else {
            this.save(costParam);
        }
        return Result.success("保存成功");
    }
    
    @Override
    public Result<?> deleteById(Integer id) {
        this.removeById(id);
        return Result.success("删除成功");
    }
}