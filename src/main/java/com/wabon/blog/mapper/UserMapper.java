package com.wabon.blog.mapper;

import com.wabon.blog.Entity.User;
import org.apache.ibatis.annotations.*;

/**
 * @description
 * @author 220419
 * @date 2026/4/28
 */
@Mapper
public interface UserMapper {
    @Select("SELECT * from user WHERE username=#{username}")
    User findByUsername(String username);
    @Select("SELECT * from user WHERE id=#{id}")
    User findById(Integer id);
    @Select("SELECT COUNT(*) FROM user WHERE username= #{username}")
    int countByUsername(String username);
    @Insert("INSERT INTO user(username, password, nickname, email) VALUES (#{username}, #{password}, #{nickname}, #{email})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(User user);
    @Update("UPDATE user SET password=#{password} WHERE id=#{userId}")
    int updatePassword(@Param("userId") Integer userId, @Param("password") String password);
}
