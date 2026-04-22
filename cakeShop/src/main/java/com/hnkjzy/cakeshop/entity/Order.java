package com.hnkjzy.cakeshop.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Data
public class Order {
    private Integer id;
    private Integer userId;
    private String orderNo;
    private BigDecimal totalAmount;
    private Integer status;
    private Date createTime;

    private List<OrderItem> orderItems;
}
