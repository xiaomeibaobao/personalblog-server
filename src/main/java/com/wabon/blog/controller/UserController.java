package com.wabon.blog.controller;

import com.wabon.blog.common.Result;
import com.wabon.blog.dto.ChangePasswordDTO;
import com.wabon.blog.dto.LoginRequest;
import com.wabon.blog.dto.RegisterRequest;
import com.wabon.blog.service.UserService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author 220419
 * @description
 * @date 2026/4/28
 */
@Slf4j
@RestController
@RequestMapping("/api/user")
public class UserController {
    @Autowired
    private UserService userService;

    /**
     * 用户注册
     * @param registerRequest
     * @return
     */
    @PostMapping("/register")
    public Result<String> register(@Valid @RequestBody RegisterRequest registerRequest) {
        userService.register(registerRequest);
        return Result.success("注册成功");
    }

    /**
     * 用户登录
     * @param loginRequest
     * @return
     */
    @PostMapping("/login")
    public Result<String> login(@Valid @RequestBody LoginRequest loginRequest) {
        String token = userService.login(loginRequest);
        return Result.success(token);
    }

    /**
     * 修改密码
     * @param dto
     * @return
     */
    @PostMapping("/changepassword")
    public Result<String> changePassword(@Valid @RequestBody ChangePasswordDTO dto) {
        log.info("修改密码数据{}", dto);
        userService.changePassword(dto.getUserId(), dto.getOldPassword(), dto.getNewPassword());
        return Result.success("密码修改成功");
    }
}
