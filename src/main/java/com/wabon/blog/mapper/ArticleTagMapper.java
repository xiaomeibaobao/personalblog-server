package com.wabon.blog.mapper;

import com.wabon.blog.Entity.ArticleTag;
import com.wabon.blog.Entity.Tag;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Map;

/**
 * @author 220419
 * @description
 * @date 2026/5/14
 */
@Mapper
public interface ArticleTagMapper {
    // 添加文章标签关联
    @Insert("INSERT INTO article_tag (article_id, tag_id) VALUES (#{articleId}, #{tagId})")
    int insert(@Param("articleId") Integer articleId, @Param("tagId") Integer tagId);
    // 删除文章的所有标签
    @Delete("DELETE FROM article_tag WHERE article_id=#{articleId}")
    int deleteByArticleId(@Param("articleId") Integer articleId);
    // 获取文章的所有标签
    List<Tag> getTagsByArticleId(@Param("articleId") Integer articleId);
    // 获取标签下的文章数量
    int getArticleCountByTagId(@Param("tagId") Integer tagId);
    // 批量插入
    void batchInsert(@Param("list") List<Map<String, Integer>> list);
    // 删除指定文章和指定标签的关联
    @Delete("DELETE FROM article_tag WHERE article_id=#{articleId} AND tag_id=#{tagId}")
    void deleteByArticleIdAndTagId(@Param("articleId") Integer articleId, @Param("tagId") Integer tagId);
}
