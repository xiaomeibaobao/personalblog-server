package com.wabon.blog.service;

import com.wabon.blog.entity.Category;
import com.wabon.blog.dto.CategoryDTO;
import com.wabon.blog.exception.BusinessException;
import com.wabon.blog.mapper.CategoryMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author 220419
 * @description
 * @date 2026/5/6
 */
@Slf4j
@Service
public class CategoryService {
    @Autowired
    private CategoryMapper categoryMapper;

    /**
     * 获取所有分类
     * @return
     */
    public List<Category> getAllCategories() {
        return categoryMapper.findAllCategory();
    }

    /**
     * 获取单个分类
     * @param id
     * @return
     */
    public Category getCategoryById(Integer id) {
        Category category = categoryMapper.findById(id);
        if(category == null) {
            throw new BusinessException(404, "分类不存在");
        }
        return category;
    }

    /**
     * 新增分类
     * @param categoryDTO
     */
    public void addCategory(CategoryDTO categoryDTO) {
        int count = categoryMapper.countByName(String.valueOf(categoryDTO.getName()));
        if(count > 0) {
            throw new BusinessException(400, "分类名已存在");
        }
        Category category = new Category();
        category.setName(categoryDTO.getName());
        int rows = categoryMapper.insert(category);
        if(rows <= 0) {
            throw new BusinessException(500, "新增分类失败");
        }
        log.info("新增分类成功：{}", categoryDTO.getName());
    }

    /**
     * 更新分类
     * @param categoryDTO
     */
    public void updateCategory(CategoryDTO categoryDTO) {
        Category category = categoryMapper.findById(categoryDTO.getId());
        if(category == null) {
            throw new BusinessException(404, "分类不存在");
        }
        if(!category.getName().equals(categoryDTO.getName())) {
            int count = categoryMapper.countByName(String.valueOf(categoryDTO.getName()));
            if(count > 0) {
                throw new BusinessException(400, "分类名已存在");
            }
        }
        Category category1 = new Category();
        category1.setName(categoryDTO.getName());
        category1.setId(categoryDTO.getId());
        int rows = categoryMapper.update(category1);
        if(rows <= 0) {
            throw new BusinessException(500, "分类更新失败");
        }
        log.info("更新分类成功: id={},name={}",categoryDTO.getId(), categoryDTO.getName());
    }
    public void deleteCategory(Integer id) {
        Category category = categoryMapper.findById(id);
        if(category == null) {
            throw new BusinessException(404, "分类不存在");
        }
        int count = categoryMapper.countArticleByCategoryId(id);
        if(count > 0) {
            throw new BusinessException(400, "该分类下还有文章，无法删除");
        }
        int rows = categoryMapper.delete(id);
        if (rows <= 0) {
            throw new BusinessException(500, "删除分类失败");
        }
        log.info("删除分类成功: id={},name={}",id, category.getName());
    }
}
