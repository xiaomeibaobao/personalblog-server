package com.wabon.blog.controller;

import com.wabon.blog.Entity.Category;
import com.wabon.blog.common.Result;
import com.wabon.blog.dto.CategoryDTO;
import com.wabon.blog.service.CategoryService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author 220419
 * @description
 * @date 2026/5/6
 */
@Slf4j
@RestController
public class CategoryController {
    @Autowired
    private CategoryService categoryService;

    /**
     * 获取所有分类（不需要登录)
     * @return
     */
    @GetMapping("/api/public/category/list")
    public Result<List<Category>> list() {
        List<Category> list = categoryService.getAllCategories();
        log.info("列表：{}", list);
        return Result.success(list);
    }

    /**
     * 获取单个分类（不需要登录）
     * @param id
     * @return
     */
    @GetMapping("/api/public/category/getcategory")
    public Result<Category> getCategory(@RequestParam int id) {
        Category category = categoryService.getCategoryById(id);
        return Result.success(category);
    }

    /**
     * 新增分类（需要登录）
     * @param dto
     * @return
     */
    @PostMapping("/api/category/add")
    public Result<String> addCategory(@Valid @RequestBody CategoryDTO dto) {
        categoryService.addCategory(dto);
        return Result.success("分类新增成功");
    }

    /**
     * 更新分类（需要登录）
     * @param dto
     * @return
     */
    @PostMapping("/api/category/udpate")
    public Result<String> udpateCategory(@Valid @RequestBody CategoryDTO dto) {
        categoryService.updateCategory(dto);
        return Result.success("分类更新成功");
    }

    /**
     * 删除分类（需要登录）
     * @param id
     * @return
     */
    @GetMapping("/api/category/delete")
    public Result<String> deleteCategory(@RequestParam int id) {
        categoryService.deleteCategory(id);
        return Result.success("分类删除成功");
    }
}
