package com.wabon.blog.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * @author 220419
 * @description
 * @date 2026/4/30
 */
@Data
@Schema
public class CommentCreateDTO {
    @NotNull(message="文章ID不能为空")
    @Schema(description = "文章id", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer articleId;
    @NotBlank(message="评论内容不能为空")
    @Schema(description = "评论内容", requiredMode = Schema.RequiredMode.REQUIRED)
    private String content;
}
