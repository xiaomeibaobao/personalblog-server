package com.wabon.blog.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

/**
 * @author 220419
 * @description
 * @date 2026/4/29
 */
@Data
@Schema
public class ArticlePublishDTO {
    @Schema(description = "文章ID")
    private Integer id;
    @NotBlank(message = "标题不能为空")
    @Schema(description = "文章标题", requiredMode = Schema.RequiredMode.REQUIRED)
    private String title;
    @NotBlank(message = "内容不能为空")
    @Schema(description = "文章内容", requiredMode = Schema.RequiredMode.REQUIRED)
    private String content;
    @Schema(description = "摘要")
    private String summary;
    @Schema(description = "封面图")
    private String cover;
    @NotNull(message="请选择分类")
    @Schema(description = "分类")
    private Integer categoryId;
    @Schema(description = "状态")
    private Integer status;
    @Schema(description = "标签ID组")
    private List<Integer> tagIds;
}
