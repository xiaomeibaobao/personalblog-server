package com.wabon.blog.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author 220419
 * @description
 * @date 2026/4/28
 */
@Data
@Schema
public class Category {
    @Schema(description = "分类id")
    private Integer id;
    @Schema(description = "分类名称")
    private String name;
    @Schema(description = "创建时间")
    private LocalDateTime create_time;
}
