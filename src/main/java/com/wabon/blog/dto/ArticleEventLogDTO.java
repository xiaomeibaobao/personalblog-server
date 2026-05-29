package com.wabon.blog.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * @author 220419
 * @description
 * @date 2026/5/29
 */
@Data
public class ArticleEventLogDTO {
    @NotBlank(message = "文章id不能为空")
    @Schema(description = "文章id", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer articleId;
    @Schema(description = "用户id")
    private Integer userId;
    @Schema(description = "时间类型 1 阅读量 2 点赞量 3 非点赞量", requiredMode = Schema.RequiredMode.REQUIRED, allowableValues = { "1", "2", "3"})
    private Integer eventType;
}
