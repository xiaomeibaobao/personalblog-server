package com.wabon.blog.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * @author 220419
 * @description
 * @date 2026/4/28
 */
@Data
@Schema(description = "用户注册")
public class RegisterRequest {
    @NotBlank(message = "用户名不能为空")
    @Size(min=2, max = 20, message="密码长度必须在2-20位之间")
    @Schema(description="用户名", requiredMode = Schema.RequiredMode.REQUIRED)
    private String username;
    @NotBlank(message = "密码不能为空")
    @Size(min=3, max=20, message="密码长度必须在3-20位之间")
    @Schema(description = "密码", requiredMode=Schema.RequiredMode.REQUIRED)
    private String password;
    @Schema(description = "昵称")
    private String nickname;
    @Schema(description = "邮箱")
    private String email;
}
