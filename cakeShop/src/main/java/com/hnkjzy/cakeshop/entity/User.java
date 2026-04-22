package com.hnkjzy.cakeshop.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.util.Date;

@Data
public class User {
    private Integer id;
    private String username;
    private String password;
    private String phone;
    private String address;
    private Integer role;
    private BigDecimal balance;
    private Date createTime;
}
