package com.wabon.blog.controller;

import com.wabon.blog.common.PageResult;
import com.wabon.blog.common.Result;
import com.wabon.blog.dto.ChangePasswordDTO;
import com.wabon.blog.dto.LoginRequest;
import com.wabon.blog.dto.RegisterRequest;
import com.wabon.blog.service.UserService;
import com.wabon.blog.vo.ArticleVO;
import com.wabon.blog.vo.UserProfileVO;
import com.wabon.blog.vo.UserVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * @author 220419
 * @description
 * @date 2026/4/28
 */
@Tag(name = "用户管理")
@Slf4j
@RestController
@RequestMapping("/api/user")
public class UserController {
    @Autowired
    private UserService userService;

    @Operation(summary = "用户注册")
    @PostMapping("/register")
    public Result<String> register(@Valid @RequestBody RegisterRequest registerRequest) {
        userService.register(registerRequest);
        return Result.success("注册成功");
    }

    @Operation(summary = "用户登录")
    @PostMapping("/login")
    public Result<String> login(@Valid @RequestBody LoginRequest loginRequest) {
        String token = userService.login(loginRequest);
        return Result.success(token);
    }

    @Operation(summary = "修改密码")
    @PostMapping("/changepassword")
    public Result<String> changePassword(@Valid @RequestBody ChangePasswordDTO dto) {
        userService.changePassword(dto.getUserId(), dto.getOldPassword(), dto.getNewPassword());
        return Result.success("密码修改成功");
    }

    @Operation(summary = "获取用户信息")
    @GetMapping("/current")
    public Result<UserVO> getUserInfo(HttpServletRequest request) {
        Integer userId = (Integer)request.getAttribute("userId");
        UserVO user = userService.getUserInfo(userId);
        return Result.success(user);
    }

    @Operation(summary = "获取用户个人主页信息")
    @GetMapping("/profile")
    public Result<UserProfileVO> getUserProfileInfo(
            @Parameter(description = "用户ID", required = true)
            @RequestParam Integer userId) {
        UserProfileVO profile = userService.getUserProfile(userId);
        return Result.success(profile);
    }

    /**
     * 获取用户发布的文章列表
     * @param pageNum
     * @param pageSize
     * @param userId
     * @return
     */
    @GetMapping("/articles")
    public Result<PageResult<ArticleVO>> getUserPublishArticles(
            @Parameter(description = "用户ID", required = true)
            @RequestParam Integer userId,
            @Parameter(description = "页码", required = true)
            @RequestParam(defaultValue="1") Integer pageNum,
            @Parameter(description = "每页条数", required = true)
            @RequestParam(defaultValue = "10") Integer pageSize) {
        PageResult<ArticleVO> articles = userService.getUserArticles(userId, pageNum, pageSize);
        return Result.success(articles);
    }
}
