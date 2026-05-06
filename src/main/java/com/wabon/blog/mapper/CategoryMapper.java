package com.wabon.blog.mapper;

import com.wabon.blog.Entity.Category;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * @author 220419
 * @description
 * @date 2026/4/29
 */
@Mapper
public interface CategoryMapper {
    // 根据ID获取分类
    @Select("SELECT * FROM category WHERE id =#{id}")
    Category findById(Integer id);
    // 获取指定ID的分类数量
    @Select("SELECT COUNT(*) FROM category WHERE id = #{id}")
    int countById(Integer id);
    // 获取所有分类并按id排序
    @Select("SELECT * FROM category ORDER BY id")
    List<Category> findAllCategory();
    // 检查分类名是否存在
    @Select("SELECT COUNT(*) FROM category WHERE name=#{name}")
    int countByName(String name);
    // 新增分类
    @Insert("INSERT INTO category(name) VALUES (#{name})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Category category);
    // 更新分类
    @Update("UPDATE category SET name=#{name} WHERE id=#{id}")
    int update(Category category);
    // 删除分类
    @Delete("DELETE FROM category WHERE id=#{id}")
    int delete(Integer id);
    // 检查是否有文章使用该分类
    @Select("SELECT count(*) FROM article WHERE category_id=#{categoryId}")
    int countArticleByCategoryId(Integer categoryId);
}
