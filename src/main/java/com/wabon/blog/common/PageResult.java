package com.wabon.blog.common;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author 220419
 * @description
 * @date 2026/5/21
 */
@Data
@Schema(description = "分页结果")
public class PageResult<T> {
    @Schema(description = "当前页数据")
    private List<T> records;
    @Schema(description = "总记录数")
    private Long total;
    @Schema(description = "当前页码")
    private Integer pageNum;
    @Schema(description = "每页条数")
    private Integer pageSize;
    @Schema(description = "总页数")
    private Integer totalPages;
}
