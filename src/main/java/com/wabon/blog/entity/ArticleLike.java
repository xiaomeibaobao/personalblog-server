package com.wabon.blog.entity;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author 220419
 * @description
 * @date 2026/5/12
 */
@Data
public class ArticleLike {
    private int id;
    private int articleId;
    private int userId;
    private LocalDateTime createTime;
}
