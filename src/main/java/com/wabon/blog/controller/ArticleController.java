package com.wabon.blog.controller;

import com.wabon.blog.Entity.Article;
import com.wabon.blog.common.Result;
import com.wabon.blog.dto.ArticleListPagDTO;
import com.wabon.blog.dto.ArticlePublishDTO;
import com.wabon.blog.dto.ArticleSearchDTO;
import com.wabon.blog.dto.ChangeArticleStatusDTO;
import com.wabon.blog.service.ArticleService;
import com.wabon.blog.vo.ArticleVO;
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
@Slf4j
@RestController
public class ArticleController {
    @Autowired
    private ArticleService articleService;

    /**
     * 发布文章（需登录）
     * @param dto
     * @param request
     * @return
     */
    @PostMapping("/api/article/publish")
    public Result<Integer> publish(@Valid @RequestBody ArticlePublishDTO dto, HttpServletRequest request) {
        Integer userId = (Integer)request.getAttribute("userId");
        Integer articleId = articleService.publishArticle(dto, userId);
        return Result.success(articleId);
    }

    /**
     * 获取已发布的文章列表
     * @return
     */
    @PostMapping("/api/public/article/list")
    public Result<Map<String, Object>> list(@RequestBody ArticleSearchDTO dto) {
        Map<String, Object> map = articleService.getPublishedArticles(dto);
        return Result.success(map);
    }
    /**
     * 获取文章详情（不需要登录）
     */
    @GetMapping("/api/public/article/{id}")
    public Result<ArticleVO> detail(@PathVariable Integer id) {
        ArticleVO info = articleService.getArticleDetail(id);
        return Result.success(info);
    }

    /**
     * 获取我的文章列表（需要登录）
     * @param request
     * @return
     */
    @GetMapping("/api/article/my")
    public Result<Map<String, Object>> my(@RequestParam(defaultValue = "1") int pageNum, @RequestParam(defaultValue = "10") int pageSize, @RequestParam(required = false) Integer status, HttpServletRequest request) {
        Integer userId = (Integer)request.getAttribute("userId");
        ArticleListPagDTO dto = new ArticleListPagDTO();
        dto.setPageNum(pageNum);
        dto.setPageSize(pageSize);
        dto.setStatus(status);
        dto.setUserId(userId);
        Map<String, Object> map = articleService.getMyArticles(dto);
        return Result.success(map);
    }

    /**
     * 更新文章（需要登录，且自己更新自己的）
     * @param dto
     * @param request
     * @return
     */
    @PostMapping("/api/article/update")
    public Result<String> update(@Valid @RequestBody ArticlePublishDTO dto, HttpServletRequest request) {
        Integer userId = (Integer)request.getAttribute("userId");
        articleService.updateArticle(dto, userId);
        return Result.success("更新成功");
    }

    /**
     * 删除文章（需要登录，且自己操作自己）
     * @param id
     * @param request
     * @return
     */
    @PostMapping("/api/article/delete")
    public Result<String> delete(@RequestParam Integer id, HttpServletRequest request) {
        Integer userId = (Integer)request.getAttribute("userId");
        articleService.deleteArticle(id, userId);
        return Result.success("删除成功");
    }

    /**
     * 文章发布下架
     * @param dto
     * @param request
     * @return
     */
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
}
