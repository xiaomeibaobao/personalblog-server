package com.wabon.blog.entity;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author 220419
 * @description
 * @date 2026/5/29
 */
@Data
public class ArticleEventLog {
    private Long id;
    private Integer articleId;
    private Integer userId;
    private Integer eventType;
    private LocalDateTime createTime;
}
