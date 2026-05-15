package com.wabon.blog.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

/**
 * @author 220419
 * @description
 * @date 2026/4/29
 */
@Data
public class ArticlePublishDTO {
    private Integer id;
    @NotBlank(message = "标题不能为空")
    private String title;
    @NotBlank(message = "内容不能为空")
    private String content;
    private String summary;
    private String cover;
    @NotNull(message="请选择分类")
    private Integer categoryId;
    private Integer status;
    private List<Integer> tagIds;
}
