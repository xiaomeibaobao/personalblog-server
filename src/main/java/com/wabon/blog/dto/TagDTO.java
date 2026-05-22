package com.wabon.blog.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * @author 220419
 * @description
 * @date 2026/5/13
 */
@Data
@Schema
public class TagDTO {
    @Schema(description = "标签id")
    private Integer id;
    @NotBlank(message = "标签名称不能为空")
    @Schema(description = "标签名称")
    private String name;
}
