package com.wabon.blog.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * @author 220419
 * @description
 * @date 2026/5/6
 */
@Data
@Schema
public class CategoryDTO {
    @Schema(description = "分类id")
    private int id;
    @NotBlank(message = "分类名称不能为空")
    @Schema(description = "分类名称")
    private String name;
}
