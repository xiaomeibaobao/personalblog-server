package com.wabon.blog.mapper;

import com.wabon.blog.entity.Tag;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * @author 220419
 * @description
 * @date 2026/5/13
 */
@Mapper
public interface TagMapper {
    // 获取所有标签（按使用次数排序）
    @Select("SELECT * FROM tag ORDER BY use_count DESC, id DESC")
    List<Tag> getAllTags();
    // 获取热门标签（前10）
    @Select("SELECT * FROM tag ORDER BY use_count DESC, id DESC LIMIT 10")
    List<Tag> getHotTags();
    //根据ID获取标签
    @Select("SELECT * FROM tag WHERE id=#{id}")
    Tag getTagById(Integer id);
    // 根据名称获取标签
    @Select("SELECT * FROM tag WHERE name=#{name}")
    Tag getTagByName(String name);
    // 新增标签
    @Insert("INSERT INTO tag(name) VALUES (#{name})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    Integer addTag(Tag tag);
    // 更新标签
    @Update("UPDATE tag SET name=#{name} WHERE id=#{id}")
    int update(Tag tag);
    // 删除标签
    @Delete("DELETE FROM tag WHERE id=#{id}")
    int deleteById(Integer id);
    // 标签使用次数+1
    @Update("UPDATE tag SET use_count=use_count+1 WHERE id=#{tagId}")
    int decrementUseCount(Integer tagId);
    // 标签使用次数-1
    @Update("UPDATE tag SET use_count=use_count-1 WHERE id=#{tagId}")
    int incrementUseCount(Integer tagId);
    // 批量插入标签
    void batchInsert(List<String> tagNames);
    void batchDelete(@Param("tagsId") List<Integer> tagsId);
}
