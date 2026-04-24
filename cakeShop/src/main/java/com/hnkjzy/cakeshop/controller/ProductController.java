package com.hnkjzy.cakeshop.controller;

import com.hnkjzy.cakeshop.entity.PageResult;
import com.hnkjzy.cakeshop.entity.Product;
import com.hnkjzy.cakeshop.entity.Result;
import com.hnkjzy.cakeshop.service.IProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")

public class ProductController {

    @Autowired
    private IProductService productService;

    /** 商品列表（支持关键字模糊搜索 + 分页） */
    @GetMapping
    public Result<PageResult<Product>> getProducts(
            @RequestParam(required = false) String keyword,
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "8") int pageSize) {
        PageResult<Product> page;
        if (keyword != null && !keyword.trim().isEmpty()) {
            page = productService.searchProducts(keyword, pageNum, pageSize);
        } else {
            page = productService.getAllProducts(pageNum, pageSize);
        }
        return Result.success(page);
    }

    /** 商品详情 */
    @GetMapping("/{id}")
    public Result<Product> getProductById(@PathVariable Integer id) {
        Product product = productService.getById(id);
        if (product == null) {
            return Result.error("商品不存在");
        }
        return Result.success(product);
    }
}
