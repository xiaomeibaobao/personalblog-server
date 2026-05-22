package com.wabon.blog.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author 220419
 * @description
 * @date 2026/5/8
 */
@Data
@Schema
public class ChangeArticleStatusDTO {
    @Schema(description = "文章id", requiredMode = Schema.RequiredMode.REQUIRED)
    private int id;
    @Schema(description = "状态：1已发布 0草稿", allowableValues = {"0", "1"}, requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer status;
}
