package com.hnkjzy.cakeshop.service;

import com.hnkjzy.cakeshop.entity.PageResult;
import com.hnkjzy.cakeshop.entity.Product;

/**
 * 商品业务接口
 */
public interface IProductService {

    /** 分页获取全部商品 */
    PageResult<Product> getAllProducts(int pageNum, int pageSize);

    /** 按关键字模糊搜索商品（分页） */
    PageResult<Product> searchProducts(String keyword, int pageNum, int pageSize);

    /** 根据 id 查询商品详情 */
    Product getById(Integer id);
}
