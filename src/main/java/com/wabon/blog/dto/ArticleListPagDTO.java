package com.wabon.blog.dto;

import lombok.Data;

/**
 * @author 220419
 * @description
 * @date 2026/5/8
 */
@Data
public class ArticleListPagDTO {
    private int pageNum;
    private int pageSize;
    private int userId;
    private Integer status;
}
