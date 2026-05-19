package com.wabon.blog.entity;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author 220419
 * @description
 * @date 2026/4/30
 */
@Data
public class Comment {
    private int id;
    private Integer articleId;
    private Integer userId;
    private String content;
    private Integer likeCount;
    private LocalDateTime createTime;
}
