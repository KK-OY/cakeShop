package com.hnkjzy.cakeshop.service;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.hnkjzy.cakeshop.entity.PageResult;
import com.hnkjzy.cakeshop.entity.Product;
import com.hnkjzy.cakeshop.mapper.ProductMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

// 已重构为 IProductService + ProductServiceImpl，此类保留供参考（不再由 Spring 管理）
// @Service
public class ProductService {
    @Autowired
    private ProductMapper productMapper;

    public PageResult<Product> getAllProducts(int pageNum, int pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<Product> list = productMapper.findAll();
        PageInfo<Product> pageInfo = new PageInfo<>(list);
        return new PageResult<>(pageInfo.getTotal(), pageInfo.getList(), pageInfo.getPageNum(), pageInfo.getPageSize(), pageInfo.getPages());
    }

    public PageResult<Product> searchProducts(String keyword, int pageNum, int pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<Product> list = productMapper.searchByName(keyword);
        PageInfo<Product> pageInfo = new PageInfo<>(list);
        return new PageResult<>(pageInfo.getTotal(), pageInfo.getList(), pageInfo.getPageNum(), pageInfo.getPageSize(), pageInfo.getPages());
    }

    public Product getById(Integer id) {
        return productMapper.findById(id);
    }
}
