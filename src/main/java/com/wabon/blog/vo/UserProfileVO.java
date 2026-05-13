package com.wabon.blog.vo;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author 220419
 * @description
 * @date 2026/5/13
 */
@Data
public class UserProfileVO {
    private Integer id;
    private String username;
    private String nickname;
    private String avatar;
    private String email;
    private LocalDateTime createTime;
    private Integer articleCount;
    private Integer totalViewCount;
    private Integer totalLikeCount;
}
