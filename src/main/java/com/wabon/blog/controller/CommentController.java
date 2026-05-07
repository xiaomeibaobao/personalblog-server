package com.wabon.blog.controller;

import com.wabon.blog.common.Result;
import com.wabon.blog.dto.CommentCreateDTO;
import com.wabon.blog.service.CommentService;
import com.wabon.blog.vo.CommentVO;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author 220419
 * @description
 * @date 2026/4/30
 */
@Slf4j
@RestController
public class CommentController {
    @Autowired
    private CommentService commentService;

    /**
     * 发表文章评论
     * @param commentCreateDTO
     * @param request
     * @return
     */
    @PostMapping("/api/comment/add")
    public Result<String> addComment(@Valid @RequestBody CommentCreateDTO commentCreateDTO, HttpServletRequest request) {
        Integer userId = (Integer)request.getAttribute("userId");
        commentService.addComment(commentCreateDTO, userId);
        return Result.success("评论成功");
    }

    /**
     * 获取文章的所有评论（不需要登录）
     * @param articleId
     * @return
     */
    @GetMapping("/api/public/comment/list")
    public Result<List<CommentVO>> getComments(@RequestParam Integer articleId) {
        List<CommentVO> comments = commentService.getCommentsByArticleId(articleId);
        log.info("输出列表" + comments);
        return Result.success(comments);
    }

    /**
     * 删除评论
     * @param commentId
     * @param request
     * @return
     */
    @GetMapping("/api/comment/delete")
    public Result<String> deleteComment(@RequestParam Integer commentId, HttpServletRequest request) {
        Integer userId = (Integer)request.getAttribute("userId");
        commentService.deleteComment(commentId, userId);
        return Result.success("评论删除成功");
    }

}
