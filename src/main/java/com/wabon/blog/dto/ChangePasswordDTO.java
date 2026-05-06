package com.wabon.blog.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * @author 220419
 * @description
 * @date 2026/5/6
 */
@Data
public class ChangePasswordDTO {
    private int userId;
    @NotBlank(message = "密码不能为空")
    @Size(min=3, max=20, message="密码长度必须在3-20位之间")
    private String oldPassword;
    @NotBlank(message = "密码不能为空")
    @Size(min=3, max=20, message="密码长度必须在3-20位之间")
    private String newPassword;
}
