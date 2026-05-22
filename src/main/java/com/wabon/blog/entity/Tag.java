package com.wabon.blog.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author 220419
 * @description
 * @date 2026/5/13
 */
@Data
@Schema
public class Tag {
    @Schema(description = "标签ID")
    private Integer id;
    @Schema(description = "标签名称")
    private String name;
    @Schema(description = "使用次数")
    private Integer useCount;
    @Schema(description = "创建时间")
    private LocalDateTime createTime;
}
