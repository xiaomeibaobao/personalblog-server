package com.wabon.blog.controller;

import com.wabon.blog.common.PageResult;
import com.wabon.blog.common.Result;
import com.wabon.blog.dto.ArticleListPagDTO;
import com.wabon.blog.dto.ArticlePublishDTO;
import com.wabon.blog.dto.ArticleSearchDTO;
import com.wabon.blog.dto.ChangeArticleStatusDTO;
import com.wabon.blog.entity.Article;
import com.wabon.blog.service.ArticleService;
import com.wabon.blog.vo.ArticleVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * @author 220419
 * @description
 * @date 2026/4/30
 */
@Tag(name = "文章管理", description = "文章操作")
@Slf4j
@RestController
public class ArticleController {
    @Autowired
    private ArticleService articleService;

    @Operation(summary = "发布文章")
    @PostMapping("/api/article/publish")
    public Result<Integer> publish(@Valid @RequestBody ArticlePublishDTO dto, HttpServletRequest request) {
        Integer userId = (Integer)request.getAttribute("userId");
        Integer articleId = articleService.publishArticle(dto, userId);
        return Result.success(articleId);
    }
    @Operation(summary = "已发布的文章列表")
    @PostMapping("/api/public/article/list")
    public Result<PageResult<ArticleVO>> list(@RequestBody ArticleSearchDTO dto) {
        PageResult<ArticleVO> map = articleService.getPublishedArticles(dto);
        return Result.success(map);
    }
    @Operation(summary = "获取文章详情")
    @GetMapping("/api/public/article/{id}")
    public Result<ArticleVO> detail(
            @Parameter(description = "文章id", required = true)
            @PathVariable Integer id,
            @Parameter(description = "用户id")
            @RequestParam(required = false) Integer userId) {
        log.info("用户id：{}", userId);
        ArticleVO info = articleService.getArticleDetail(id, userId);
        return Result.success(info);
    }

    @Operation(description = "获取我的文章列表")
    @GetMapping("/api/article/my")
    public Result<PageResult<ArticleVO>> my(
            @Parameter(description = "页码")
            @RequestParam(defaultValue = "1") int pageNum,
            @Parameter(description = "每页条数")
            @RequestParam(defaultValue = "10") int pageSize,
            @Parameter(description = "状态：1已发布 0草稿")
            @Schema(allowableValues = {"0", "1"})
            @RequestParam(required = false) Integer status, HttpServletRequest request) {
        Integer userId = (Integer)request.getAttribute("userId");
        ArticleListPagDTO dto = new ArticleListPagDTO();
        dto.setPageNum(pageNum);
        dto.setPageSize(pageSize);
        dto.setStatus(status);
        dto.setUserId(userId);
        PageResult<ArticleVO> pageResult = articleService.getMyArticles(dto);
        return Result.success(pageResult);
    }

    @Operation(summary = "更新文章")
    @PostMapping("/api/article/update")
    public Result<String> update(@Valid @RequestBody ArticlePublishDTO dto, HttpServletRequest request) {
        Integer userId = (Integer)request.getAttribute("userId");
        articleService.updateArticle(dto, userId);
        return Result.success("更新成功");
    }

    @Operation(summary = "删除文章")
    @PostMapping("/api/article/delete")
    public Result<String> delete(
            @Parameter(description = "文章ID", required = true)
            @RequestParam Integer id, HttpServletRequest request) {
        Integer userId = (Integer)request.getAttribute("userId");
        articleService.deleteArticle(id, userId);
        return Result.success("删除成功");
    }

    @Operation(summary = "文章发布下架")
    @PostMapping("/api/article/statusupdate")
    public Result<String> statusUpdate(@Valid @RequestBody ChangeArticleStatusDTO dto, HttpServletRequest request) {
        Integer userId = (Integer)request.getAttribute("userId");
        articleService.updateStatus(dto, userId);
        if(dto.getStatus() == 1) {
            return Result.success("文章发布成功");
        } else {
            return Result.success("文章下架成功");
        }
    }
    @Operation(summary = "获取热门文章（按阅读量）")
    @GetMapping("/api/hot/view")
    public Result<List<ArticleVO>> getHotArticlesByView(
            @Parameter(description = "获取数量，默认10")
            @RequestParam(defaultValue = "10") int limit
            ) {
        List<ArticleVO> articles = articleService.getHotArticlesByView(limit);
        return Result.success(articles);
    }
    @Operation(summary = "获取热门文章（按点赞量）")
    @GetMapping("/api/hot/like")
    public Result<List<ArticleVO>> getHotArticlesByLike(
            @Parameter(description = "获取数量，默认10")
            @RequestParam(defaultValue = "10") int limit
    ) {
        List<ArticleVO> articles = articleService.getHotArticlesByLike(limit);
        return Result.success(articles);
    }
    @Operation(summary = "获取热门文章排行榜")
    @GetMapping("/api/hot/rank")
    public Result<List<ArticleVO>> getHotArticlesRank(
            @Parameter(description = "获取数量，默认10")
            @RequestParam(defaultValue = "10") int limit) {
        return Result.success(articleService.getHotArticleRank(limit));
    }
    @GetMapping("/api/hot/hour/rank")
    @Operation(summary = "获取小时榜（近一小时热门文章）")
    public Result<List<ArticleVO>> getHourlyRank(
            @Parameter(description = "获取数量，默认10")
            @RequestParam(defaultValue = "10") int limit) {
        List<ArticleVO> articles = articleService.getHourlyRank();
        if (articles != null && articles.size() > limit) {
            articles = articles.subList(0, limit);
        }
        return Result.success(articles);
    }
}
