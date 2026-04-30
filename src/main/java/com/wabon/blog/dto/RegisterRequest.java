package com.wabon.blog.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * @author 220419
 * @description
 * @date 2026/4/28
 */
@Data
public class RegisterRequest {
    @NotBlank(message = "用户名不能为空")
    @Size(min=2, max = 20, message="密码长度必须在2-20位之间")
    private String username;
    @NotBlank(message = "密码不能为空")
    @Size(min=3, max=20, message="密码长度必须在3-20位之间")
    private String password;
    private String nickname;
    private String email;
}
