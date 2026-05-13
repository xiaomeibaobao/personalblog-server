package com.wabon.blog.controller;

import com.wabon.blog.Entity.User;
import com.wabon.blog.common.Result;
import com.wabon.blog.dto.ChangePasswordDTO;
import com.wabon.blog.dto.LoginRequest;
import com.wabon.blog.dto.RegisterRequest;
import com.wabon.blog.service.UserService;
import com.wabon.blog.vo.UserProfileVO;
import com.wabon.blog.vo.UserVO;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Options;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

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
        log.info("触发登录");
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

    /**
     * 获取用户信息
     * @param request
     * @return
     */
    @GetMapping("/current")
    public Result<UserVO> getUserInfo(HttpServletRequest request) {
        Integer userId = (Integer)request.getAttribute("userId");
        UserVO user = userService.getUserInfo(userId);
        return Result.success(user);
    }

    /**
     * 获取用户个人主页信息
     * @param userId
     * @return
     */
    @GetMapping("/profile")
    public Result<UserProfileVO> getUserProfileInfo(@RequestParam Integer userId) {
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
    public Result<Map<String, Object>> getUserPublishArticles(
            @RequestParam Integer userId,
            @RequestParam(defaultValue="1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize) {
        Map<String, Object> articles = userService.getUserArticles(userId, pageNum, pageSize);
        return Result.success(articles);
    }
}
