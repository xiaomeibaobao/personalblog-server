package com.wabon.blog.service;

import com.wabon.blog.common.PageResult;
import com.wabon.blog.dto.*;
import com.wabon.blog.entity.Article;
import com.wabon.blog.entity.ArticleEventLog;
import com.wabon.blog.entity.Tag;
import com.wabon.blog.exception.BusinessException;
import com.wabon.blog.mapper.*;
import com.wabon.blog.utils.RedisUtils;
import com.wabon.blog.vo.ArticleEventLogVO;
import com.wabon.blog.vo.ArticleVO;
import io.netty.util.Timeout;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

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
    @Autowired
    private TagMapper tagMapper;
    @Autowired
    private ArticleTagMapper articleTagMapper;
    @Autowired
    private RedisUtils redisUtils;
    @Autowired
    private ArticleEventLogMapper articleEventLogMapper;

    private static final String HOT_ARTICLES_BY_VIEW_KEY = "hot_articles_by_view";
    private static final String HOT_ARTICLES_BY_LIKE_KEY = "hot_articles_by_like";
    private static final long HOT_ARTICLES_TTL = 60 * 60;

    private static final String HOT_VIEW_RANK_KEY = "rank:view";
    private static final String HOT_LIKE_RANK_KEY = "rank:like";

    private static final String ARTICLE_VIEW_RANK_KEY = "rank:article:view";

    private static final String HOURLY_VIEW_RANK_KEY = "rank:hourly:view";

    /**
     * 记录阅读事件（每次查看文章时调用）
     * @param dto
     */
    public void recordViewEvent(ArticleEventLogDTO dto) {
        int idx = articleEventLogMapper.insert(dto);
        if(idx <= 0) {
            throw new BusinessException("事件记录失败");
        }
    }
    /**
     * 获取文章文章（按阅读量排序，带缓存）
     * @param limit
     * @return
     */
//    public List<ArticleVO> getHotArticlesByView(int limit) {
//        // String方案
//        String cacheKey = HOT_ARTICLES_BY_VIEW_KEY + ":" + limit;
//        // 1、先从Redis获取
//        List<ArticleVO> cached = (List<ArticleVO>) redisUtils.get(cacheKey);
//        if(cached != null && !cached.isEmpty()) {
//            log.info("从Redis获取热门文章（阅读量），数量：{}", cached.size());
//            return cached;
//        }
//        // 2、从数据库查询
//        log.info("从数据库查询热门文章（阅读量），limit：{}", limit);
//        List<ArticleVO> articles = articleMapper.getHotArticles(limit);
//        // 3、存入Redis
//        if(articles != null && !articles.isEmpty()) {
//            redisUtils.set(cacheKey, articles, HOT_ARTICLES_TTL, TimeUnit.SECONDS);
//        }
//        return articles;
//    }
    public List<ArticleVO> getHotArticlesByView(int limit) {
        Set<Object> articleIds = redisUtils.zReverseRange(HOT_VIEW_RANK_KEY, 0, limit - 1);
        if(articleIds == null || articleIds.isEmpty()) {
            return articleMapper.getHotArticles(limit);
        }
        log.info("从Redis ZSet 获取热门文章，文章ID：{}", articleIds);
        List<ArticleVO> articles = articleMapper.getByIds(articleIds);
        return sortByOrder(articles, articleIds);
    }

    private List<ArticleVO> sortByOrder(List<ArticleVO> articles, Set<Object> articleIds) {
        Map<Integer, ArticleVO> map = new HashMap<>();
        for(ArticleVO article : articles) {
            map.put(article.getId(), article);
        }
        List<ArticleVO> result = new ArrayList<>();
        for(Object id : articleIds) {
            ArticleVO article = map.get(Integer.parseInt(id.toString()));
            if(article != null) {
                result.add(article);
            }
        }
        return result;
    }

    /**
     * 获取热门文章（按点赞数排序，带缓存）
     * @param limit
     * @return
     */
//    public List<ArticleVO> getHotArticlesByLike(int limit) {
//        String cacheKey = HOT_ARTICLES_BY_LIKE_KEY + ":" + limit;
//        List<ArticleVO> cached = (List<ArticleVO>) redisUtils.get(cacheKey);
//        if(cached != null && !cached.isEmpty()) {
//            log.info("从Redis获取热门文章（点赞数），数量：{}", cached.size());
//            return cached;
//        }
//        log.info("从数据库查询热门文章（点赞数），limit：{}", limit);
//        List<ArticleVO> articles = articleMapper.getHotArticlesByLikes(limit);
//        if(articles != null && !articles.isEmpty()) {
//            redisUtils.set(cacheKey, articles, HOT_ARTICLES_TTL, TimeUnit.SECONDS);
//        }
//        return articles;
//    }
    public List<ArticleVO> getHotArticlesByLike(int limit) {
        Set<Object> articleIds = redisUtils.zReverseRange(HOT_LIKE_RANK_KEY, 0, limit - 1);
        if(articleIds == null || articleIds.isEmpty()) {
            List<ArticleVO> articles = articleMapper.getHotArticlesByLikes(limit);
            return articles;
        }
        log.info("从Redis ZSet获取热门文章，文章ID: {}", articleIds);
        List<ArticleVO> articles = articleMapper.getByIds(articleIds);
        return sortByOrder(articles, articleIds);
    }

    /**
     * 清空热门文章缓存
     */
    public void clearHotArticlesCache() {
        // 清除所有热门文章相关的缓存
        Set<String> keys = redisUtils.getKeys("hot_articles*");
        log.info("缓存key：{}", keys);
        if(keys != null && !keys.isEmpty()) {
            for(String key : keys) {
                redisUtils.delete(key);
            }
        }
        log.info("清除所有热门文章缓存");
    }


    /**
     * 发布文章
     * @param articlePublishDTO
     * @param userId
     * @return
     */
    @Transactional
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
        // 保存标签关联
        if(articlePublishDTO.getTagIds() != null && !articlePublishDTO.getTagIds().isEmpty()) {
//            for(Integer tagId : articlePublishDTO.getTagIds()) {
//                if(tagMapper.getTagById(tagId) == null) {
//                    throw new BusinessException(404, "标签不存在");
//                }
//                int articleTagIdx = articleTagMapper.insert(article.getId(), tagId);
//                if(articleTagIdx <= 0) {
//                    throw new BusinessException("标签关联失败");
//                }
//                int tagIdx = tagMapper.decrementUseCount(tagId);
//                if(tagIdx <= 0) {
//                    throw new BusinessException("更新标签使用次数失败");
//                }
//            }
            List<Map<String, Integer>> list = new ArrayList<>();
            for(Integer tagId : articlePublishDTO.getTagIds()) {
                tagMapper.decrementUseCount(tagId);
                Map<String, Integer> map = new HashMap<>();
                map.put("tagId", tagId);
                map.put("articleId", article.getId());
                list.add(map);
            }
            articleTagMapper.batchInsert(list);
        }
        // 添加到 Redis ZSet（初始分数为 0）
        redisUtils.zAdd(HOT_VIEW_RANK_KEY, article.getId().toString(), 0);
        redisUtils.zAdd(HOT_LIKE_RANK_KEY, article.getId().toString(), 0);
        clearHotArticlesCache();
        return article.getId();
    }

    /**
     * 获取已发布的文章
     * @return
     */
    public PageResult<ArticleVO> getPublishedArticles(ArticleSearchDTO dto) {
        int pageNum = dto.getPageNum();
        int pageSize = dto.getPageSize();
        int offset = (pageNum - 1) * pageSize;
        List<ArticleVO> articles = articleMapper.getPublishedArticles(dto, offset);
        log.info("文章列表：{}", articles);
        Integer total = articleMapper.countPublishedArticles(dto) == null ? 0 : articleMapper.countPublishedArticles(dto);
        log.info("total:{}",total);
        int totalPages = (int) Math.ceil((double)total / pageSize);
        PageResult result = new PageResult<>();
        result.setRecords(articles);
        result.setTotal((long)total);
        result.setPageNum(pageNum);
        result.setPageSize(pageSize);
        result.setTotalPages(totalPages);
        return result;
    }

    /**
     * 获取文章详情
     * @param id
     * @return
     */
    public ArticleVO getArticleDetail(Integer id, Integer userId) {
        // 增加文章阅读量
        articleMapper.incrementViewCount(id);
        ArticleVO article = articleMapper.getArticleById(id);
        if(article == null) {
            throw new BusinessException(404, "文章不存在");
        }
        // 获取文章标签
        List<Tag> tags = articleTagMapper.getTagsByArticleId(id);
        article.setTags(tags);
        log.debug("文章阅读量+1，ID：{}", id);
        Double score = redisUtils.zScore(HOT_VIEW_RANK_KEY, id.toString());
        if(score == null) {
            redisUtils.zAdd(HOT_VIEW_RANK_KEY, id.toString(), article.getViewCount());
        } else {
            redisUtils.zIncrementScore(HOT_VIEW_RANK_KEY, id.toString(), 1);
        }
        // 将文章的阅读分值+1
        redisUtils.zAdd(ARTICLE_VIEW_RANK_KEY, id.toString(), 1);
        ArticleEventLogDTO articleEventLogDTO = new ArticleEventLogDTO();
        articleEventLogDTO.setArticleId(id);
        articleEventLogDTO.setUserId(userId);
        articleEventLogDTO.setEventType(1);
        recordViewEvent(articleEventLogDTO);
        return article;
    }

    /**
     * 获取我的文章详情
     * @param dto
     * @return
     */
    public PageResult<ArticleVO> getMyArticles(ArticleListPagDTO dto) {
        int pageNum = dto.getPageNum();
        int pageSize = dto.getPageSize();
        int userId = dto.getUserId();
        Integer status = dto.getStatus();
        int offset = (pageNum - 1) * pageSize;
        List<ArticleVO> articles = articleMapper.getMyArticles(userId, status, offset, pageSize);
        int total = articleMapper.countByUserId(userId);
        int totalPages = (int) Math.ceil((double)total / pageSize);
        PageResult<ArticleVO> pageResult = new PageResult<>();
        pageResult.setRecords(articles);
        pageResult.setTotal((long)total);
        pageResult.setPageNum(pageNum);
        pageResult.setPageSize(pageSize);
        pageResult.setTotalPages(totalPages);
        return pageResult;
    }

    /**
     * 更新文章
     * @param articlePublishDTO
     * @param userId
     */
    @Transactional
    public void updateArticle(ArticlePublishDTO articlePublishDTO, Integer userId) {
        log.info("标签列表：{}", articlePublishDTO.getTagIds());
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
        if(articlePublishDTO.getTagIds() != null) {
            List<Integer> tagIds = articlePublishDTO.getTagIds();
            List<Tag> oldTags = articleTagMapper.getTagsByArticleId(article.getId());
            Set<Integer> oldTagIds = oldTags.stream().map(Tag::getId).collect(Collectors.toSet());
            Set<Integer> toDeleteTagIds = new HashSet<>(oldTagIds);
            toDeleteTagIds.removeAll(tagIds);
            Set<Integer> toAddTagIds = new HashSet<>(tagIds);
            toAddTagIds.removeAll(oldTagIds);
            for(Integer tagId: toDeleteTagIds) {
                articleTagMapper.deleteByArticleIdAndTagId(article.getId(), tagId);
                tagMapper.incrementUseCount(tagId);
                log.debug("删除文章标签关联：article={},tagId={}", article.getId(), tagId);
            }
            for(Integer tagId: toAddTagIds) {
                if(tagMapper.getTagById(tagId) == null) {
                    throw new BusinessException(404, "标签不存在：" + tagId);
                }
                articleTagMapper.insert(article.getId(), tagId);
                tagMapper.decrementUseCount(tagId);
                log.debug("新增文章标签关联：article={},tagId={}", article.getId(), tagId);
            }
        }
        clearHotArticlesCache();
    }
    @Transactional
    public void deleteArticle(Integer id, Integer userId) {
        ArticleVO articleVO = articleMapper.getArticleById(id);
        if(articleVO == null) {
            throw new BusinessException(404, "文章不存在");
        }
        if(!articleVO.getUserId().equals(userId)) {
            throw new BusinessException(403, "无权删除他人的文章");
        }
        // 获取文章使用的标签列表
        List<Tag> tags = articleTagMapper.getTagsByArticleId(id);
        // 减少标签次数
        tags.forEach(tag -> tagMapper.incrementUseCount(tag.getId()));
        int rows = articleMapper.deleteById(id);
        if (rows <= 0) {
            throw new BusinessException("删除文章失败");
        }
        log.info("用户{}删除文章成功，文章ID：{}", userId, id);
        clearHotArticlesCache();
        redisUtils.zRemove(HOT_VIEW_RANK_KEY, id.toString());
        redisUtils.zRemove(HOT_LIKE_RANK_KEY, id.toString());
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
    @Transactional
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
        if (dto.getStatus() == 1) {
            // 上架：添加到 ZSet
            redisUtils.zAdd(HOT_VIEW_RANK_KEY, articleVO.getId(), articleVO.getViewCount());
            redisUtils.zAdd(HOT_LIKE_RANK_KEY, articleVO.getId(), articleVO.getLikeCount());
        } else {
            // 下架：从 ZSet 移除
            redisUtils.zRemove(HOT_VIEW_RANK_KEY, articleVO.getId());
            redisUtils.zRemove(HOT_LIKE_RANK_KEY, articleVO.getId());
        }
        clearHotArticlesCache();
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

    /**
     * 获取热门文章排行榜
     * @param limit
     * @return
     */
    public List<ArticleVO> getHotArticleRank(int limit) {
        Set<Object> topArticleIds = redisUtils.zReverseRange(ARTICLE_VIEW_RANK_KEY, 0, limit - 1);
        if(topArticleIds == null || topArticleIds.isEmpty()) {
            return new ArrayList<>();
        }
        List<ArticleVO> articles = articleMapper.getByIds(topArticleIds);
        return sortByOrder(articles, topArticleIds);
    }

    /**
     * 定时任务调用，计算并缓存小时榜
     */
    public void calcalateAndCacheHourlyRank() {
        List<ArticleEventLogVO> stats = articleEventLogMapper.getEventStatusByHour(1, 10);
        if(stats == null || stats.isEmpty()) {
            return;
        }
        Set<Object> articleIds = new HashSet<>();
        for(ArticleEventLogVO stat: stats) {
            articleIds.add(stat.getArticleId());
        }
        List<ArticleVO> articles = articleMapper.getByIds(articleIds);
        List<ArticleVO> sortArticles = sortByOrder(articles, articleIds);
        redisUtils.set(HOURLY_VIEW_RANK_KEY, sortArticles, 15, TimeUnit.MINUTES);
        log.info("小时榜计算完成，共 {} 篇文章", sortArticles.size());
    }
    public List<ArticleVO> getHourlyRank() {
        List<ArticleVO> cached = (List<ArticleVO>) redisUtils.get(HOURLY_VIEW_RANK_KEY);
        log.info("小时榜数据：{}", cached);
        if(cached != null) {
            return cached;
        }
        // 缓存未命中时，手动计算一次
        calcalateAndCacheHourlyRank();
        return (List<ArticleVO>) redisUtils.get(HOURLY_VIEW_RANK_KEY);
    }
}
