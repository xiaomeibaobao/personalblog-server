package com.wabon.blog.mapper;

import com.wabon.blog.dto.ArticleEventLogDTO;
import com.wabon.blog.entity.ArticleEventLog;
import com.wabon.blog.vo.ArticleEventLogVO;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * @author 220419
 * @description
 * @date 2026/5/29
 */
@Mapper
public interface ArticleEventLogMapper {
    @Insert("INSERT INTO article_event_log(article_id, user_id, event_type) VALUES (#{articleId}, #{userId}, #{eventType})")
    int insert(ArticleEventLogDTO articleEventLog);
    List<ArticleEventLogVO> getEventStatusByHour(@Param("eventType") int eventType, @Param("limit") int limit);
}
