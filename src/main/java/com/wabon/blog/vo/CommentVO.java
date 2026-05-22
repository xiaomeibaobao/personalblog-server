package com.wabon.blog.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author 220419
 * @description
 * @date 2026/4/30
 */
@Data
@Schema
public class CommentVO {
    @Schema(description = "评论id")
    private int id;
    @Schema(description = "文章id")
    private Integer articleId;
    @Schema(description = "评论内容")
    private String content;
    @Schema(description = "评论用户id")
    private Integer userId;
    @Schema(description = "评论用户名称")
    private String authorName;
    @Schema(description = "点赞量")
    private Integer likeCount;
    @Schema(description = "创建时间")
    private LocalDateTime createTime;
}
