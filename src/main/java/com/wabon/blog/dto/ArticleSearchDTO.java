package com.wabon.blog.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author 220419
 * @description
 * @date 2026/5/8
 */
@Data
@Schema(description = "文章查询参数")
public class ArticleSearchDTO {
    @Schema(description = "标题", example = "", requiredMode = Schema.RequiredMode.REQUIRED)
    private String keyword;
    @Schema(description = "分类id")
    private Integer categoryId;
    @Schema(description = "状态")
    private Integer status;
    @Schema(description = "标签id")
    private Integer tagId;
    @Schema(description = "页码", defaultValue = "1")
    private Integer pageNum;
    @Schema(description = "每页条数", defaultValue = "10")
    private Integer pageSize;
}
