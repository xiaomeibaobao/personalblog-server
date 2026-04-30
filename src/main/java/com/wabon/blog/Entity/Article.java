package com.wabon.blog.Entity;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author 220419
 * @description
 * @date 2026/4/29
 */
@Data
public class Article {
    private Integer id;
    private String title;
    private String content;
    private String summary;
    private String cover;
    private Integer categoryId;
    private Integer userId;
    private Integer viewCount;
    private Integer likeCount;
    private Integer status; // 1 已发布 0 草稿
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
