package com.wabon.blog.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author 220419
 * @description
 * @date 2026/5/21
 */
@Data
@Schema
public class ArticleLikeStatusAndLikeCount {
    @Schema(description = "是否被点赞")
    private Boolean isLiked;
    @Schema(description = "点赞量")
    private Integer likeCount;
}
