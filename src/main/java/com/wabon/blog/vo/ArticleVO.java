package com.wabon.blog.vo;

import com.wabon.blog.Entity.Tag;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @author 220419
 * @description
 * @date 2026/4/29
 */
@Data
public class ArticleVO {
    private Integer id;
    private String title;
    private String content;
    private String summary;
    private String cover;
    private Integer categoryId;
    private String categoryName;
    private Integer userId;
    private String authorName;
    private Integer viewCount;
    private Integer likeCount;
    private Integer status;
    private List<Tag> tags;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
