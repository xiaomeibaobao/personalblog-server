package com.wabon.blog.controller;

import com.wabon.blog.entity.Tag;
import com.wabon.blog.common.Result;
import com.wabon.blog.dto.TagDTO;
import com.wabon.blog.service.TagService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author 220419
 * @description
 * @date 2026/5/14
 */
@io.swagger.v3.oas.annotations.tags.Tag(name="标签管理")
@Slf4j
@RestController
@RequestMapping("/api/tag")
public class TagController {
    @Autowired
    private TagService tagService;
    @Operation(summary = "获取所有标签")
    @GetMapping("/list")
    public Result<List<Tag>> getAllTags() {
       List<Tag> tags = tagService.getAllTags();
       return Result.success(tags);
    }
    @Operation(summary = "获取热门标签")
    @GetMapping("/hot")
    public Result<List<Tag>> getHotTags() {
        List<Tag> tags = tagService.getHotTags();
        return Result.success(tags);
    }
    @Operation(summary = "新增标签")
    @PostMapping("/add")
    public Result<Integer> addTag(@Valid @RequestBody TagDTO dto) {
        Integer tagId = tagService.addTag(dto);
        return Result.success(tagId);
    }
    @Operation(summary = "更新标签")
    @PostMapping("/update")
    public Result<String> updateTag(@Valid @RequestBody TagDTO dto) {
        tagService.updateTag(dto);
        return Result.success("标签更新成功");
    }
    @Operation(summary = "删除标签")
    @PostMapping("/delete")
    public Result<String> deleteTag(
            @Parameter(description = "标签id", required = true)
            @RequestParam Integer tagId) {
        tagService.deleteTag(tagId);
        return Result.success("标签删除成功");
    }
    @Operation(summary = "批量新增标签")
    @PostMapping("/batchinsert")
    public Result<List<Integer>> batchInsertTag(
            @Parameter(description = "标签名称列表")
            @Valid @RequestBody List<String> list) {
        return Result.success(tagService.batchInsertTag(list));
    }
    @Operation(summary="批量删除标签")
    @PostMapping("/batchdelete")
    public Result<String> batchDeleteTag(
            @Parameter(description = "标签id组")
            @RequestBody List<Integer> tagIds) {
        tagService.batchDeleteTag(tagIds);
        return Result.success("批量删除标签成功");
    }
}
