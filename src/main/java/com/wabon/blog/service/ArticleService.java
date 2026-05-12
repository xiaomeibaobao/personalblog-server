package com.wabon.blog.service;

import com.wabon.blog.Entity.Article;
import com.wabon.blog.dto.ArticleListPagDTO;
import com.wabon.blog.dto.ArticlePublishDTO;
import com.wabon.blog.dto.ArticleSearchDTO;
import com.wabon.blog.dto.ChangeArticleStatusDTO;
import com.wabon.blog.exception.BusinessException;
import com.wabon.blog.mapper.ArticleMapper;
import com.wabon.blog.mapper.CategoryMapper;
import com.wabon.blog.vo.ArticleVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * @author 220419
 * @description
 * @date 2026/4/29
 */
@Slf4j
@Service
public class ArticleService {
    @Autowired
    private ArticleMapper articleMapper;
    @Autowired
    private CategoryMapper categoryMapper;

    /**
     * 发布文章
     * @param articlePublishDTO
     * @param userId
     * @return
     */
    public Integer publishArticle(ArticlePublishDTO articlePublishDTO, Integer userId) {
        if(articlePublishDTO.getCategoryId() != null) {
            int count = categoryMapper.countById(articlePublishDTO.getCategoryId());
            if(count == 0) {
                throw new BusinessException(400, "分类不存在");
            }
        }
        Article article = new Article();
        article.setTitle(articlePublishDTO.getTitle());
        article.setContent(articlePublishDTO.getContent());
        article.setSummary(articlePublishDTO.getSummary());
        article.setCover(articlePublishDTO.getCover());
        article.setCategoryId(articlePublishDTO.getCategoryId());
        article.setUserId(userId);
        article.setStatus(articlePublishDTO.getStatus() != null ? articlePublishDTO.getStatus() : 0);
        int idx = articleMapper.insert(article);
        if(idx <= 0) {
            throw new BusinessException("发布文章失败");
        }
        log.info("用户{}发布文章成功", userId);
        return article.getId();
    }

    /**
     * 获取已发布的文章
     * @return
     */
    public Map<String, Object> getPublishedArticles(ArticleSearchDTO dto) {
        int pageNum = dto.getPageNum();
        int pageSize = dto.getPageSize();
        int offset = (pageNum - 1) * pageSize;
        List<ArticleVO> articles = articleMapper.getPublishedArticles(dto, offset);
        Integer total = articleMapper.countPublishedArticles(dto) == null ? 0 : articleMapper.countPublishedArticles(dto);
        log.info("total:{}",total);
        int totalPages = (int) Math.ceil((double)total / pageSize);
        Map<String, Object> result = new HashMap<>();
        result.put("records", articles);
        result.put("total", total);
        result.put("pageNum", pageNum);
        result.put("pageSize", pageSize);
        result.put("totalPages", totalPages);
        return result;
    }

    /**
     * 获取文章详情
     * @param id
     * @return
     */
    public ArticleVO getArticleDetail(Integer id) {
        // 增加文章阅读量
        articleMapper.incrementViewCount(id);
        ArticleVO article = articleMapper.getArticleById(id);
        if(article == null) {
            throw new BusinessException(404, "文章不存在");
        }
        return article;
    }

    /**
     * 获取我的文章详情
     * @param userId
     * @return
     */
    public Map<String, Object> getMyArticles(ArticleListPagDTO dto) {
        int pageNum = dto.getPageNum();
        int pageSize = dto.getPageSize();
        int userId = dto.getUserId();
        Integer status = dto.getStatus();
        int offset = (pageNum - 1) * pageSize;
        List<ArticleVO> articles = articleMapper.getMyArticles(userId, status, offset, pageSize);
        int total = articleMapper.countByUserId(userId);
        int totalPages = (int) Math.ceil((double)total / pageSize);
        Map<String, Object> result = new HashMap<>();
        result.put("records", articles);
        result.put("total", total);
        result.put("pageNum", pageNum);
        result.put("pageSize", pageSize);
        result.put("totalPages", totalPages);
        return result;
    }

    /**
     * 更新文章
     * @param articlePublishDTO
     * @param userId
     */
    public void updateArticle(ArticlePublishDTO articlePublishDTO, Integer userId) {
        ArticleVO articlevo = articleMapper.getArticleById(articlePublishDTO.getId());
        if(articlePublishDTO.getCategoryId() != null) {
            int count = categoryMapper.countById(articlePublishDTO.getCategoryId());
            if(count == 0) {
                throw new BusinessException(400, "分类不存在");
            }
        }
        if(articlevo == null) {
            throw new BusinessException(404, "文章不存在");
        }
        if(!articlevo.getUserId().equals(userId)) {
            throw new BusinessException(403, "无权修改他人的文章");
        }
        Article article = new Article();
        article.setTitle(articlePublishDTO.getTitle());
        article.setContent(articlePublishDTO.getContent());
        article.setSummary(articlePublishDTO.getSummary());
        article.setCover(articlePublishDTO.getCover());
        article.setCategoryId(articlePublishDTO.getCategoryId());
        article.setStatus(articlePublishDTO.getStatus() != null ? articlePublishDTO.getStatus() : 0);
        article.setId(articlePublishDTO.getId());
        int rows = articleMapper.update(article);
        if (rows <= 0) {
            throw new BusinessException("更新文章失败");
        }
        log.info("用户 {} 更新文章成功，文章ID：{}", userId, articlePublishDTO.getId());
    }
    public void deleteArticle(Integer id, Integer userId) {
        ArticleVO articleVO = articleMapper.getArticleById(id);
        if(articleVO == null) {
            throw new BusinessException(404, "文章不存在");
        }
        if(!articleVO.getUserId().equals(userId)) {
            throw new BusinessException(403, "无权删除他人的文章");
        }
        int rows = articleMapper.deleteById(id);
        if (rows <= 0) {
            throw new BusinessException("删除文章失败");
        }
        log.info("用户{}删除文章成功，文章ID：{}", userId, id);
    }
    public void checkArticle(Integer id) {
        Integer count = articleMapper.countById(id);
        if(count <= 0) {
            throw new BusinessException(404, "文章不存在");
        }
    }

    /**
     * 文章上架发布
     * @param dto
     */
    public void updateStatus(ChangeArticleStatusDTO dto, Integer userId) {
        ArticleVO articleVO = articleMapper.getArticleById(dto.getId());
        if(articleVO == null) {
            throw new BusinessException(400, "文章不存在");
        }
        if(!articleVO.getUserId().equals(userId)) {
            throw new BusinessException(400, "无权修改他人的文章");
        }
        Integer idx = articleMapper.updateStatus(dto);
        if(idx <= 0) {
            if(dto.getStatus() == 1) {
                throw new BusinessException(400, "文章发布失败");
            } else {
                throw new BusinessException(400, "文章下架失败");
            }
        }
    }

    /**
     * 获取文章点赞量
     * @param articleId
     * @return
     */
    public Integer getLikeCount(Integer articleId) {
        if(articleMapper.countById(articleId) <= 0) {
            throw new BusinessException(404, "文章不存在");
        }
        return articleMapper.getLikeCount(articleId);
    }
}
