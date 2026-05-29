package com.wabon.blog.service;

import com.wabon.blog.dto.ArticleEventLogDTO;
import com.wabon.blog.exception.BusinessException;
import com.wabon.blog.mapper.ArticleLikeMapper;
import com.wabon.blog.mapper.ArticleMapper;
import com.wabon.blog.utils.RedisUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * @author 220419
 * @description
 * @date 2026/5/12
 */
@Service
public class ArticleLikeService {
    @Autowired
    private ArticleLikeMapper articleLikeMapper;
    @Autowired
    private ArticleMapper articleMapper;
    @Autowired
    private ArticleService articleService;
    @Autowired
    private RedisUtils redisUtils;

    private static final String HOT_LIKE_RANK_KEY = "rank:like";

    /**
     * 文章点赞
     * @param articleId
     * @param userId
     * @return
     */
    @Transactional
    public boolean articleLike(Integer articleId, Integer userId) {
        if(articleMapper.countById(articleId) <= 0) {
            throw new BusinessException(404, "文章不存在");
        }
        if(articleLikeMapper.count(articleId, userId) > 0) {
            throw new BusinessException(400, "已经点过赞了");
        }
        articleLikeMapper.insert(articleId, userId);
        articleMapper.incrementLikeCount(articleId);
        redisUtils.zIncrementScore(HOT_LIKE_RANK_KEY, articleId.toString(), 1);
        articleService.clearHotArticlesCache();
        ArticleEventLogDTO articleEventLogDTO = new ArticleEventLogDTO();
        articleEventLogDTO.setArticleId(articleId);
        articleEventLogDTO.setUserId(userId);
        articleEventLogDTO.setEventType(2);
        articleService.recordViewEvent(articleEventLogDTO);
        return true;
    }

    /**
     * 取消点赞
     * @param articleId
     * @param userId
     * @return
     */
    @Transactional
    public boolean articleUnLike(Integer articleId, Integer userId) {
        if(articleMapper.countById(articleId) <= 0) {
            throw new BusinessException(404, "文章不存在");
        }
        if(articleLikeMapper.count(articleId, userId) <= 0) {
            throw new BusinessException(400, "没有点过赞");
        }
        articleLikeMapper.delete(articleId, userId);
        articleMapper.decrementLikeCount(articleId);
        redisUtils.zIncrementScore(HOT_LIKE_RANK_KEY, articleId.toString(), -1);
        articleService.clearHotArticlesCache();
        ArticleEventLogDTO articleEventLogDTO = new ArticleEventLogDTO();
        articleEventLogDTO.setArticleId(articleId);
        articleEventLogDTO.setUserId(userId);
        articleEventLogDTO.setEventType(1);
        articleService.recordViewEvent(articleEventLogDTO);
        return true;
    }

    /**
     * 是否点赞
     * @param articleId
     * @param userId
     * @return
     */
    public boolean isLike(Integer articleId, Integer userId) {
        return articleLikeMapper.count(articleId, userId) > 0;
    }
}
