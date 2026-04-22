package com.hnkjzy.cakeshop.mapper;

import com.hnkjzy.cakeshop.entity.Order;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface OrderMapper {

    @Options(useGeneratedKeys = true, keyProperty = "id")
    @Insert("insert into orders(user_id, order_no, total_amount, status, create_time) values(#{userId}, #{orderNo}, #{totalAmount}, #{status}, now())")
    int insert(Order order);

    @Select("select * from orders where user_id = #{userId} order by id desc")
    List<Order> findByUserId(@Param("userId") Integer userId);

    @Select("select * from orders where id = #{id}")
    Order findById(@Param("id") Integer id);

    @Update("update orders set status = #{status} where id = #{id}")
    int updateStatus(@Param("id") Integer id, @Param("status") Integer status);
}
