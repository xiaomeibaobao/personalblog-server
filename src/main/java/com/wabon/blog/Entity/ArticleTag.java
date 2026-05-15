package com.wabon.blog.Entity;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author 220419
 * @description
 * @date 2026/5/13
 */
@Data
public class ArticleTag {
    private Integer id;
    private Integer articleId;
    private Integer tagId;
    private LocalDateTime createTime;
}
