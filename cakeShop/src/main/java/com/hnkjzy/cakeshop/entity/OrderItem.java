package com.hnkjzy.cakeshop.entity;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class OrderItem {
    private Integer id;
    private Integer orderId;
    private Integer productId;
    private Integer quantity;
    private BigDecimal price;

    private com.hnkjzy.cakeshop.entity.Product product;
}
