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
}
