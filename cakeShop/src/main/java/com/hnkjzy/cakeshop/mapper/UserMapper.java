package com.hnkjzy.cakeshop.mapper;

import com.hnkjzy.cakeshop.entity.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Update;
import java.math.BigDecimal;

@Mapper
public interface UserMapper {

    @Select("select * from users where username = #{username}")
    User findByUsername(@Param("username") String username);

    @Select("select * from users where username = #{username} and password = #{password}")
    User login(@Param("username") String username, @Param("password") String password);

    @Options(useGeneratedKeys = true, keyProperty = "id")
    @Insert("insert into users(username, password, phone, address, role, create_time) values(#{username}, #{password}, #{phone}, #{address}, #{role}, #{createTime})")
    int insert(User user);
    
    @Select("select * from users where id = #{id}")
    User findById(@Param("id") Integer id);

    @Update("update users set password = #{password}, phone = #{phone}, address = #{address} where id = #{id}")
    int updateInfo(User user);

    @Update("update users set balance = balance + #{amount} where id = #{id}")
    int addBalance(@Param("id") Integer id, @Param("amount") BigDecimal amount);

    @Update("update users set balance = balance - #{amount} where id = #{id} and balance >= #{amount}")
    int deductBalance(@Param("id") Integer id, @Param("amount") BigDecimal amount);
}
