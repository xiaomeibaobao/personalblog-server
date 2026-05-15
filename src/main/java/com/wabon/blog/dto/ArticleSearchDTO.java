package com.wabon.blog.dto;

import lombok.Data;

import java.util.List;

/**
 * @author 220419
 * @description
 * @date 2026/5/8
 */
@Data
public class ArticleSearchDTO {
    private String keyword; // 关键词
    private Integer categoryId; // 分类ID
    private Integer status; // 状态
    private Integer tagId;
    private Integer pageNum; // 页码
    private Integer pageSize; // 每页条数
}
