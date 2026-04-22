package com.hnkjzy.cakeshop.mapper;

import com.hnkjzy.cakeshop.entity.OrderItem;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface OrderItemMapper {

    @Insert("insert into order_items(order_id, product_id, quantity, price) values(#{orderId}, #{productId}, #{quantity}, #{price})")
    int insert(OrderItem orderItem);

    @Select("select * from order_items where order_id = #{orderId}")
    @Results({
        @Result(property = "id", column = "id"),
        @Result(property = "orderId", column = "order_id"),
        @Result(property = "productId", column = "product_id"),
        @Result(property = "quantity", column = "quantity"),
        @Result(property = "price", column = "price"),
        @Result(property = "product", column = "product_id", one = @One(select = "com.hnkjzy.cakeshop.mapper.ProductMapper.findById"))
    })
    List<OrderItem> findByOrderId(@Param("orderId") Integer orderId);
}
