package com.wabon.blog.controller;

import com.wabon.blog.entity.Category;
import com.wabon.blog.common.Result;
import com.wabon.blog.dto.CategoryDTO;
import com.wabon.blog.service.CategoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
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
@Tag(name="分类管理")
@Slf4j
@RestController
public class CategoryController {
    @Autowired
    private CategoryService categoryService;

    @Operation(summary = "获取所有分类")
    @GetMapping("/api/public/category/list")
    public Result<List<Category>> list() {
        List<Category> list = categoryService.getAllCategories();
        log.info("列表：{}", list);
        return Result.success(list);
    }

    @Operation(summary = "获取单个分类")
    @GetMapping("/api/public/category/getcategory")
    public Result<Category> getCategory(
            @Parameter(description = "分类id")
            @RequestParam int id) {
        Category category = categoryService.getCategoryById(id);
        return Result.success(category);
    }

    @Operation(summary = "新增分类")
    @PostMapping("/api/category/add")
    public Result<String> addCategory(@Valid @RequestBody CategoryDTO dto) {
        categoryService.addCategory(dto);
        return Result.success("分类新增成功");
    }

    @Operation(summary = "更新分类")
    @PostMapping("/api/category/udpate")
    public Result<String> udpateCategory(@Valid @RequestBody CategoryDTO dto) {
        categoryService.updateCategory(dto);
        return Result.success("分类更新成功");
    }

    @Operation(summary = "删除分类")
    @GetMapping("/api/category/delete")
    public Result<String> deleteCategory(
            @Parameter(description = "分类id")
            @RequestParam int id) {
        categoryService.deleteCategory(id);
        return Result.success("分类删除成功");
    }
}
