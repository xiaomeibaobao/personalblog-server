package com.wabon.blog.vo;

import com.wabon.blog.entity.Tag;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @author 220419
 * @description
 * @date 2026/4/29
 */
@Data
@Schema(description = "文章信息")
public class ArticleVO {
    @Schema(description = "文章ID")
    private Integer id;
    @Schema(description = "文章标题")
    private String title;
    @Schema(description = "文章内容")
    private String content;
    @Schema(description = "文章摘要")
    private String summary;
    @Schema(description = "封面图URL")
    private String cover;
    @Schema(description = "分类ID")
    private Integer categoryId;
    @Schema(description = "分类名称")
    private String categoryName;
    @Schema(description = "作者ID")
    private Integer userId;
    @Schema(description = "作者名称")
    private String authorName;
    @Schema(description = "阅读量")
    private Integer viewCount;
    @Schema(description = "点赞数")
    private Integer likeCount;
    @Schema(description = "状态：1 已发布 0 草稿", allowableValues = { "0", "1"})
    private Integer status;
    @Schema(description = "标签列表")
    private List<Tag> tags;
    @Schema(description = "创建时间")
    private LocalDateTime createTime;
    @Schema(description = "更新时间")
    private LocalDateTime updateTime;
}
