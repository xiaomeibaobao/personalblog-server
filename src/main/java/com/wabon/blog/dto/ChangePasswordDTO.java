package com.wabon.blog.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * @author 220419
 * @description
 * @date 2026/5/6
 */
@Data
@Schema
public class ChangePasswordDTO {
    @Schema(description = "用户ID", requiredMode = Schema.RequiredMode.REQUIRED)
    private int userId;
    @NotBlank(message = "密码不能为空")
    @Size(min=3, max=20, message="密码长度必须在3-20位之间")
    @Schema(description = "旧密码", requiredMode = Schema.RequiredMode.REQUIRED)
    private String oldPassword;
    @NotBlank(message = "密码不能为空")
    @Size(min=3, max=20, message="密码长度必须在3-20位之间")
    @Schema(description = "新密码", requiredMode = Schema.RequiredMode.REQUIRED)
    private String newPassword;
}
