package com.example.wms.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.wms.common.Result;
import com.example.wms.entity.ProductParam;
import com.example.wms.service.ProductParamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * 产品控制器
 */
@RestController
@RequestMapping("/api/product")
@CrossOrigin
public class ProductController {
    
    @Autowired
    private ProductParamService productParamService;
    
    /**
     * 获取产品列表
     */
    @GetMapping("/list")
    public Result<Page<ProductParam>> list(@RequestParam Map<String, Object> params) {
        return productParamService.listPage(params);
    }
    
    /**
     * 获取所有产品（下拉框用）
     */
    @GetMapping("/all")
    public Result<?> listAll() {
        return productParamService.listAll();
    }
    
    /**
     * 获取产品详情
     */
    @GetMapping("/{productCode}")
    public Result<ProductParam> getByProductCode(@PathVariable String productCode) {
        return productParamService.getByProductCode(productCode);
    }
    
    /**
     * 创建产品
     */
    @PostMapping
    public Result<?> create(@RequestBody ProductParam productParam) {
        return productParamService.create(productParam);
    }
    
    /**
     * 更新产品
     */
    @PutMapping("/{productCode}")
    public Result<?> update(@PathVariable String productCode, @RequestBody ProductParam productParam) {
        productParam.setProductCode(productCode);
        return productParamService.update(productParam);
    }
    
    /**
     * 删除产品
     */
    @DeleteMapping("/{productCode}")
    public Result<?> delete(@PathVariable String productCode) {
        return productParamService.delete(productCode);
    }
}