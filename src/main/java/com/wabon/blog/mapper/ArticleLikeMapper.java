package com.wabon.blog.mapper;

import org.apache.ibatis.annotations.*;

/**
 * @author 220419
 * @description
 * @date 2026/5/12
 */
@Mapper
public interface ArticleLikeMapper {
    //点赞
    @Insert("INSERT INTO article_like(article_id, user_id) VALUES (#{articleId}, #{userId})")
    int insert(@Param("articleId") Integer articleId, @Param("userId") Integer userId);
    // 取消点赞
    @Delete("DELETE FROM article_like WHERE article_id=#{articleId} AND user_id=#{userId}")
    int delete(@Param("articleId") Integer articleId, @Param("userId") Integer userId);
    //查询是否已点赞
    @Select("SELECT COUNT(*) FROM article_like WHERE article_id=#{articleId} AND user_id=#{userId}")
    int count(@Param("articleId") Integer articleId, @Param("userId") Integer userId);
    //获取点赞
    @Select("SELECT COUNT(*) FROM article_like WHERE article_id=#{articleId}")
    int getLikeCount(Integer articleId);
}
