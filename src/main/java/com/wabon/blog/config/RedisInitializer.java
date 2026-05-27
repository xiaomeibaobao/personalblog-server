package com.wabon.blog.config;

import com.wabon.blog.entity.Article;
import com.wabon.blog.mapper.ArticleMapper;
import com.wabon.blog.utils.RedisUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * @author 220419
 * @description
 * @date 2026/5/27
 */
@Slf4j
@Component
public class RedisInitializer implements CommandLineRunner {

    @Autowired
    private ArticleMapper articleMapper;

    @Autowired
    private RedisUtils redisUtil;

    private static final String RANK_VIEW_KEY = "rank:view";
    private static final String RANK_LIKE_KEY = "rank:like";

    @Override
    public void run(String... args) throws Exception {
        // 检查阅读榜是否需要初始化
        if (redisUtil.zSize(RANK_VIEW_KEY) == 0) {
            log.info("开始初始化 Redis 热门文章排行榜...");

            // 获取所有已发布的文章
            List<Article> articles = articleMapper.findAllPublishedArticles();

            if (articles != null && !articles.isEmpty()) {
                for (Article article : articles) {
                    // 添加到阅读榜
                    redisUtil.zAdd(RANK_VIEW_KEY, article.getId().toString(), article.getViewCount());
                    // 添加到点赞榜
                    redisUtil.zAdd(RANK_LIKE_KEY, article.getId().toString(), article.getLikeCount());
                }
                log.info("Redis 热门文章排行榜初始化完成，共 {} 篇文章", articles.size());
            } else {
                log.info("暂无文章，跳过初始化");
            }
        } else {
            log.info("Redis 热门文章排行榜已存在，跳过初始化");
        }
    }
}
