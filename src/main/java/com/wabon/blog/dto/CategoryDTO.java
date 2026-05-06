package com.wabon.blog.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * @author 220419
 * @description
 * @date 2026/5/6
 */
@Data
public class CategoryDTO {
    private int id;
    @NotBlank(message = "分类名称不能为空")
    private String name;
}
