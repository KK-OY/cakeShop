package com.hnkjzy.cakeshop.mapper;

import com.hnkjzy.cakeshop.entity.Cart;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface CartMapper {

    @Select("select * from carts where user_id = #{userId}")
    @Results({
        @Result(property = "id", column = "id"),
        @Result(property = "userId", column = "user_id"),
        @Result(property = "productId", column = "product_id"),
        @Result(property = "quantity", column = "quantity"),
        @Result(property = "createTime", column = "create_time"),
        @Result(property = "product", column = "product_id", one = @One(select = "com.hnkjzy.cakeshop.mapper.ProductMapper.findById"))
    })
    List<Cart> findByUserId(@Param("userId") Integer userId);

    @Select("select * from carts where user_id = #{userId} and product_id = #{productId}")
    Cart findByUserIdAndProductId(@Param("userId") Integer userId, @Param("productId") Integer productId);

    @Insert("insert into carts(user_id, product_id, quantity, create_time) values(#{userId}, #{productId}, #{quantity}, now())")
    int insert(Cart cart);

    @Update("update carts set quantity = #{quantity} where id = #{id}")
    int updateQuantity(@Param("id") Integer id, @Param("quantity") Integer quantity);

    @Delete("delete from carts where id = #{id}")
    int deleteById(@Param("id") Integer id);

    @Delete("delete from carts where user_id = #{userId}")
    int deleteByUserId(@Param("userId") Integer userId);
}
