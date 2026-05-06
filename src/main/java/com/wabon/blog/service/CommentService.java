package com.wabon.blog.service;

import com.wabon.blog.Entity.Comment;
import com.wabon.blog.dto.CommentCreateDTO;
import com.wabon.blog.exception.BusinessException;
import com.wabon.blog.mapper.ArticleMapper;
import com.wabon.blog.mapper.CommentMapper;
import com.wabon.blog.vo.CommentVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author 220419
 * @description
 * @date 2026/4/30
 */
@Slf4j
@Service
public class CommentService {
    @Autowired
    private CommentMapper commentMapper;
    @Autowired
    private ArticleService articleService;
    public void addComment(CommentCreateDTO commentCreateDTO, Integer userId) {
        articleService.checkArticle(commentCreateDTO.getArticleId());
        Comment comment = new Comment();
        comment.setArticleId(commentCreateDTO.getArticleId());
        comment.setUserId(userId);
        comment.setContent(commentCreateDTO.getContent());
        comment.setLikeCount(0);
        Integer idx = commentMapper.insert(comment);
        if(idx <= 0) {
            throw new BusinessException(404, "发表评论失败");
        }
        log.info("用户{}对文章{}发表评论成功", userId, commentCreateDTO.getArticleId());
    }
    public List<CommentVO> getCommentsByArticleId(Integer articleId) {
        if(articleId == null) {
            throw new BusinessException(404, "文章id不能为空");
        }
        log.info("文章id：" + articleId);
        articleService.checkArticle(articleId);
        return commentMapper.getByArticleId(articleId);
    }
    public void deleteComment(Integer commentId, Integer userId) {
        int count = commentMapper.countById(commentId);
        if(count <= 0) {
            throw new BusinessException(404, "评论不存在");
        }
        Integer commentUserId = commentMapper.getUserIdById(commentId);
        if(!commentUserId.equals(userId)) {
            throw new BusinessException(403, "只能删除自己的评论");
        }
        int rows = commentMapper.deleteById(commentId);
        if(rows <= 0) {
            throw new BusinessException("删除评论失败");
        }
        log.info("用户{}删除评论{}成功", userId, commentId);
    }
}
