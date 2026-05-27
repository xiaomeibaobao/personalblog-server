package com.wabon.blog.mapper;

import com.wabon.blog.entity.Article;
import com.wabon.blog.dto.ArticleSearchDTO;
import com.wabon.blog.dto.ChangeArticleStatusDTO;
import com.wabon.blog.vo.ArticleVO;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Set;

/**
 * @author 220419
 * @description
 * @date 2026/4/29
 */
@Mapper
public interface ArticleMapper {
    /**
     * 发布文章
     * @param article
     * @return
     */
    @Insert("INSERT INTO article(title, content, summary, cover, category_id, user_id, status) VALUES " +
            "(#{title}, #{content}, #{summary}, #{cover}, #{categoryId}, #{userId}, #{status})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Article article);
    // 获取文章列表（含作者、分类名）
    List<ArticleVO> getPublishedArticles(@Param("dto") ArticleSearchDTO dto, @Param("offset") int offset);
    // 根据ID获取文章详情（含作者、分类名）
    ArticleVO getArticleById(Integer id);
    // 获取我的文章列表（含分类名）
    List<ArticleVO> getMyArticles(@Param("userId") Integer userId, @Param("status") Integer status, @Param("offset") int offset, @Param("pageSize") int pageSize);
    /**
     * 更新文章
     * @param article
     * @return
     */
    @Update("UPDATE article SET title=#{title}, content=#{content}, summary=#{summary}, cover=#{cover}" +
            ", category_id=#{categoryId}, status=#{status} WHERE id = #{id}")
    int update(Article article);

    /**
     * 删除文章
     * @param id
     * @return
     */
    @Delete("DELETE FROM article WHERE id = #{id}")
    int deleteById(Integer id);

    /**
     * 增加阅读量
     * @param id
     * @return
     */
    @Update("UPDATE article SET view_count = view_count + 1 WHERE id = #{id}")
    int incrementViewCount(Integer id);

    /**
     * 增加阅读量
     * @param id
     * @return
     */
    @Update("UPDATE article SET like_count = like_count + 1 WHERE id = #{id}")
    int incrementLikeCount(Integer id);
    /**
     * 减少点赞量
     * @param id
     * @return
     */
    @Update("UPDATE article SET like_count = like_count - 1 WHERE id = #{id}")
    int decrementLikeCount(Integer id);
    @Select("SELECT COUNT(*) FROM article WHERE id=#{id}")
    int countById(Integer id);
    @Update("UPDATE article SET status=#{status} WHERE id = #{id}")
    int updateStatus(ChangeArticleStatusDTO dto);
//    @Select("SELECT COUNT(*) FROM article WHERE status=1")
    Integer countPublishedArticles(ArticleSearchDTO dto);
    // 获取用户的文章总数
    @Select("SELECT COUNT(*) FROM article WHERE user_id=#{userId}")
    int countByUserId(@Param("userId") Integer userId);
    // 获取用户发布或者草稿的文章总数
    @Select("SELECT COUNT(*) FROM article WHERE user_id=#{userId} AND status=#{status}")
    int countByUserIdAndStatus(@Param("userId") Integer userId, @Param("status") Integer status);
    @Select("SELECT like_count FROM article WHERE id=#{articleId}")
    int getLikeCount(@Param("articleId") Integer articleId);
    // 获取热门文章（按阅读量排序）
    List<ArticleVO> getHotArticles(@Param("limit") int limit);
    // 获取热门文章（按点赞数排序）
    List<ArticleVO> getHotArticlesByLikes(@Param("limit") int limit);
    List<ArticleVO> getByIds(@Param("ids") Set<Object> ids);
    // 获取所有已发布的文章（用于Redis初始化）
    @Select("SELECT id, view_count, like_count FROM article WHERE status = 1")
    List<Article> findAllPublishedArticles();
}
