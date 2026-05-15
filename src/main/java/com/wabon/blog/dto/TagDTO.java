package com.wabon.blog.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * @author 220419
 * @description
 * @date 2026/5/13
 */
@Data
public class TagDTO {
    private Integer id;
    @NotBlank(message = "标签名称不能为空")
    private String name;
}
