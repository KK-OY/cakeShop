package com.hnkjzy.cakeshop.mapper;

import com.hnkjzy.cakeshop.entity.Product;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import java.util.List;

@Mapper
public interface ProductMapper {

    @Select("select * from products order by id desc")
    List<Product> findAll();

    @Select("select * from products where name like concat('%', #{keyword}, '%')")
    List<Product> searchByName(@Param("keyword") String keyword);

    @Select("select * from products where id = #{id}")
    Product findById(@Param("id") Integer id);

    /**
     * 扣减库存（乐观锁保护：要求 stock >= quantity 才执行）
     * @return 受影响行数，0 则表示库存不足
     */
    @Update("update products set stock = stock - #{quantity} where id = #{id} and stock >= #{quantity}")
    int deductStock(@Param("id") Integer id, @Param("quantity") Integer quantity);
}
