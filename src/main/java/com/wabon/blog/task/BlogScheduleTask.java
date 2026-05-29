package com.wabon.blog.task;

import com.wabon.blog.service.ArticleService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 * @author 220419
 * @description
 * @date 2026/5/29
 */
@Component
@Slf4j
public class BlogScheduleTask {
    @Autowired
    private ArticleService articleService;
    @Scheduled(cron = "0 */10 * * * ?") // 每10分钟执行一次
    public void calculateHourlyRank() {
        log.info("开始执行定时任务：计算过去一小时得热门文章排行榜");
        articleService.calcalateAndCacheHourlyRank();
    }
}
