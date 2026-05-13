package com.wabon.blog.mapper;

import com.wabon.blog.Entity.User;
import com.wabon.blog.vo.UserProfileVO;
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
    /**
     * 获取用户信息
     * @param id
     * @return
     */
    @Select("SELECT id, username, nickname, avatar, email, create_time FROM user WHERE id = #{id}")
    UserProfileVO getUserProfile(Integer id);

    /**
     * 获取用户的文章统计（已发布的）
     * @param id
     * @return
     */
    @Select("SELECT COUNT(*) FROM article WHERE user_id=#{id} AND status=1")
    int countArticle(Integer id);

    /**
     * 获取用户文章的总阅读量
     * @param userId
     * @return
     */
    @Select("SELECT COALESCE(SUM(view_count), 0) FROM article WHERE user_id=#{userId} AND status=1")
    Integer getTotalViewCount(Integer userId);

    /**
     * 获取用户文章的总点赞量
     * @param userId
     * @return
     */
    @Select("SELECT COALESCE(SUM(like_count), 0) FROM article WHERE user_id=#{userId} AND status=1")
    Integer getTotalLikeCount(Integer userId);
}
