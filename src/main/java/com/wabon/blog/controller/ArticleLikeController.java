package com.wabon.blog.controller;

import com.wabon.blog.common.Result;
import com.wabon.blog.service.ArticleLikeService;
import com.wabon.blog.service.ArticleService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * @author 220419
 * @description
 * @date 2026/5/12
 */
@RestController
@RequestMapping("/api/articlelike")
public class ArticleLikeController {
    @Autowired
    private ArticleLikeService articleLikeService;
    @Autowired
    private ArticleService articleService;
    @PostMapping("/like")
    public Result<String> like(@RequestParam Integer articleId, HttpServletRequest request) {
        Integer userId = (Integer)request.getAttribute("userId");
        articleLikeService.articleLike(articleId, userId);
        return Result.success("点赞成功");
    }
    @PostMapping("/unlike")
    public Result<String> unlike(@RequestParam Integer articleId, HttpServletRequest request) {
        Integer userId = (Integer)request.getAttribute("userId");
        articleLikeService.articleUnLike(articleId, userId);
        return Result.success("取消点赞成功");
    }
    @GetMapping("/status")
    public Result<Map<String, Object>> getArticleLikeStatus(@RequestParam Integer articleId, HttpServletRequest request) {
        Integer userId = (Integer)request.getAttribute("userId");
        Map<String, Object> map = new HashMap<>();
        map.put("liked", userId != null ? articleLikeService.isLike(articleId, userId) : false);
        map.put("count", articleService.getLikeCount(articleId));
        return Result.success(map);
    }
}
