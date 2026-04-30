package com.wabon.blog.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * @author 220419
 * @description
 * @date 2026/4/30
 */
@Data
public class CommentCreateDTO {
    @NotNull(message="文章ID不能为空")
    private Integer articleId;
    @NotBlank(message="评论内容不能为空")
    private String content;
}
