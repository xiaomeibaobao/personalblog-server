package com.wabon.blog.vo;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author 220419
 * @description
 * @date 2026/4/30
 */
@Data
public class CommentVO {
    private int id;
    private Integer articleId;
    private String content;
    private Integer userId;
    private String authorName;
    private Integer likeCount;
    private LocalDateTime createTime;
}
