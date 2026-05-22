package com.wabon.blog.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author 220419
 * @description
 * @date 2026/5/13
 */
@Data
@Schema(description = "用户个人主页信息")
public class UserProfileVO {
    @Schema(description = "用户ID")
    private Integer id;
    @Schema(description = "用户名称")
    private String username;
    @Schema(description = "昵称")
    private String nickname;
    @Schema(description = "头像URL")
    private String avatar;
    @Schema(description = "邮箱")
    private String email;
    @Schema(description = "创建时间")
    private LocalDateTime createTime;
    @Schema(description = "文章数量")
    private Integer articleCount;
    @Schema(description = "总阅读量")
    private Integer totalViewCount;
    @Schema(description = "总点赞量")
    private Integer totalLikeCount;
}
