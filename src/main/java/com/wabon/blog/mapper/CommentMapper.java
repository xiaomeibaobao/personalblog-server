package com.wabon.blog.mapper;

import com.wabon.blog.Entity.Comment;
import com.wabon.blog.vo.CommentVO;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * @author 220419
 * @description
 * @date 2026/4/30
 */
@Mapper
public interface CommentMapper {
    /**
     * 发表评论
     * @param comment
     * @return
     */
    @Insert("INSERT INTO comment(article_id, user_id, content, like_count) VALUES " +
            "(#{articleId}, #{userId}, #{content}, #{likeCount})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Comment comment);

    /**
     * 获取文章的所有评论（喊作者名）
     * @param articleId
     * @return
     */
    @Select("SELECT c.*, u.username as authorName " +
            "FROM comment c " +
            "LEFT JOIN user u ON c.user_id = u.id" +
            "WHERE c.article_id = #{articleId} " +
            "ORDER BY c.create_time DESC")
    List<CommentVO> getByArticleId(Integer articleId);

    /**
     * 删除评论
     * @param id
     * @return
     */
    @Delete("DELETE FROM comment WHERE id = #{id}")
    int deleteById(Integer id);

    /**
     * 判断评论是否存在
     * @param id
     * @return
     */
    @Select("SELECT count(*) FROM comment WHERE id = #{id}")
    int countById(Integer id);
    /**
     * 获取评论的作者ID（用于权限校验）
     * @param id
     * @return
     */
    @Select("SELECT user_id FROM comment WHERE id=#{id}")
    Integer getUserIdById(Integer id);
}
