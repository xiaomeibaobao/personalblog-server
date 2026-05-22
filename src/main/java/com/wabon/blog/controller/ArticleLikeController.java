package com.wabon.blog.controller;

import com.wabon.blog.common.Result;
import com.wabon.blog.service.ArticleLikeService;
import com.wabon.blog.service.ArticleService;
import com.wabon.blog.vo.ArticleLikeStatusAndLikeCount;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import org.springdoc.core.service.GenericParameterService;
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
@Tag(name="文章点赞")
@RestController
@RequestMapping("/api/articlelike")
public class ArticleLikeController {
    @Autowired
    private ArticleLikeService articleLikeService;
    @Autowired
    private ArticleService articleService;
    @Autowired
    private GenericParameterService parameterBuilder;

    @Operation(summary = "点赞文章")
    @PostMapping("/like")
    public Result<String> like(
            @Parameter(description = "文章id")
            @RequestParam Integer articleId, HttpServletRequest request) {
        Integer userId = (Integer)request.getAttribute("userId");
        articleLikeService.articleLike(articleId, userId);
        return Result.success("点赞成功");
    }

    @Operation(summary = "取消点赞")
    @PostMapping("/unlike")
    public Result<String> unlike(
            @Parameter(description = "文章id")
            @RequestParam Integer articleId, HttpServletRequest request) {
        Integer userId = (Integer)request.getAttribute("userId");
        articleLikeService.articleUnLike(articleId, userId);
        return Result.success("取消点赞成功");
    }
    @Operation(summary = "获取文章是否被点赞，以及文章点赞量")
    @GetMapping("/status")
    public Result<ArticleLikeStatusAndLikeCount> getArticleLikeStatus(
            @Parameter(description = "文章id")
            @RequestParam Integer articleId, HttpServletRequest request) {
        Integer userId = (Integer)request.getAttribute("userId");
        ArticleLikeStatusAndLikeCount target = new ArticleLikeStatusAndLikeCount();
        target.setIsLiked(userId != null ? articleLikeService.isLike(articleId, userId) : false);
        target.setLikeCount(articleService.getLikeCount(articleId));
        return Result.success(target);
    }
}
