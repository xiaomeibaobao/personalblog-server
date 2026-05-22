package com.wabon.blog.service;

import com.wabon.blog.common.PageResult;
import com.wabon.blog.entity.User;
import com.wabon.blog.dto.LoginRequest;
import com.wabon.blog.dto.RegisterRequest;
import com.wabon.blog.exception.BusinessException;
import com.wabon.blog.mapper.ArticleMapper;
import com.wabon.blog.mapper.UserMapper;
import com.wabon.blog.utils.JwtUtil;
import com.wabon.blog.utils.PasswordUtil;
import com.wabon.blog.vo.ArticleVO;
import com.wabon.blog.vo.UserProfileVO;
import com.wabon.blog.vo.UserVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author 220419
 * @description
 * @date 2026/4/28
 */
@Slf4j
@Service
public class UserService {
    @Autowired
    private UserMapper userMapper;
    @Autowired
    private ArticleMapper articleMapper;

    @Autowired
    private JwtUtil jwtUtil;
    /**
     * 用户注册
     */
    public void register(RegisterRequest registerRequest) {
        int count = userMapper.countByUsername(registerRequest.getUsername());
        if(count > 0) {
            throw new BusinessException(400, "用户名已存在");
        }
        User user = new User();
        user.setUsername(registerRequest.getUsername());
        user.setPassword(PasswordUtil.encode(registerRequest.getPassword()));
        user.setEmail(registerRequest.getEmail());
        user.setNickname(registerRequest.getNickname());
        int idx = userMapper.insert(user);
        if(idx <= 0) {
            throw new BusinessException(500, "注册失败，请稍后再试！");
        }
        log.info("用户注册成功:{}", registerRequest.getUsername());
    }

    /**
     * 用户登录
     * @param loginRequest
     * @return
     */
    public String login(LoginRequest loginRequest) {
        User user = userMapper.findByUsername(loginRequest.getUsername());
        if(user == null) {
            throw new BusinessException(500, "用户不存在");
        }

        if(!PasswordUtil.matches(loginRequest.getPassword(), user.getPassword())) {
            throw new BusinessException(500, "密码错误");
        }
        String token = JwtUtil.generateToken(user.getId(), user.getUsername());
        return token;
    }
    // 修改密码
    public void changePassword(Integer userId, String oldPassword, String newPassword) {
        User user = userMapper.findById(userId);
        if(user == null) {
            throw new BusinessException(404, "用户不存在");
        }
        if(!PasswordUtil.matches(oldPassword, user.getPassword())) {
            throw new BusinessException(400, "旧密码错误");
        }
        user.setPassword(PasswordUtil.encode(newPassword));
        userMapper.updatePassword(userId, user.getPassword());
    }
    public UserVO getUserInfo(Integer userId) {
        User user = userMapper.findById(userId);
        if(user == null) {
            throw new BusinessException(404, "用户不存在");
        }
        UserVO userVO = new UserVO();
        BeanUtils.copyProperties(user, userVO);
        log.info("用户信息:{}", user);
        return userVO;
    }

    /**
     * 获取用户个人主页信息
     * @param userId
     * @return
     */
    public UserProfileVO getUserProfile(Integer userId) {
        UserProfileVO profile = userMapper.getUserProfile(userId);
        log.info("用户信息：{}", profile);
        if(profile == null) {
            throw new BusinessException(404, "用户不存在");
        }
        profile.setArticleCount(userMapper.countArticle(userId));
        profile.setTotalViewCount(userMapper.getTotalViewCount(userId));
        profile.setTotalLikeCount(userMapper.getTotalLikeCount(userId));
        return profile;
    }

    /**
     * 获取用户发布的文章列表
     * @param userId
     * @param pageNum
     * @param pageSize
     * @return
     */
    public PageResult<ArticleVO> getUserArticles(Integer userId, int pageNum, int pageSize) {
        if(userMapper.findById(userId) == null) {
            throw new BusinessException(404, "用户不存在");
        }
        int offset = (pageNum - 1) * pageSize;
        List<ArticleVO> articleList = articleMapper.getMyArticles(userId, 1, offset, pageSize);
        int total = articleMapper.countByUserIdAndStatus(userId, 1);
        int totalPages = (int)Math.ceil((double)total / pageSize);
        PageResult<ArticleVO> pageResult = new PageResult<>();
        pageResult.setTotal((long)total);
        pageResult.setTotalPages(totalPages);
        pageResult.setRecords(articleList);
        pageResult.setPageNum(pageNum);
        pageResult.setPageSize(pageSize);
        return pageResult;
    }
}
