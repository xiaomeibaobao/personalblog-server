package com.wabon.blog.controller;

import com.wabon.blog.entity.Tag;
import com.wabon.blog.common.Result;
import com.wabon.blog.dto.TagDTO;
import com.wabon.blog.service.TagService;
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
@Slf4j
@RestController
@RequestMapping("/api/tag")
public class TagController {
    @Autowired
    private TagService tagService;
    // 获取所有标签（公开）
    @GetMapping("/list")
    public Result<List<Tag>> getAllTags() {
       List<Tag> tags = tagService.getAllTags();
       return Result.success(tags);
    }
    // 获取热门标签（公开）
    @GetMapping("/hot")
    public Result<List<Tag>> getHotTags() {
        List<Tag> tags = tagService.getHotTags();
        return Result.success(tags);
    }
    // 新增标签
    @PostMapping("/add")
    public Result<Integer> addTag(@Valid @RequestBody TagDTO dto) {
        Integer tagId = tagService.addTag(dto);
        return Result.success(tagId);
    }
    // 更新标签
    @PostMapping("/update")
    public Result<String> updateTag(@Valid @RequestBody TagDTO dto) {
        tagService.updateTag(dto);
        return Result.success("标签更新成功");
    }
    // 删除标签
    @PostMapping("/delete")
    public Result<String> deleteTag(@RequestParam Integer tagId) {
        tagService.deleteTag(tagId);
        return Result.success("标签删除成功");
    }
    // 批量新增标签
    @PostMapping("/batchinsert")
    public Result<List<Integer>> batchInsertTag(@Valid @RequestBody List<String> list) {
        return Result.success(tagService.batchInsertTag(list));
    }
    // 批量删除标签
    @PostMapping("/batchdelete")
    public Result<String> batchDeleteTag(@RequestBody List<Integer> tagIds) {
        tagService.batchDeleteTag(tagIds);
        return Result.success("批量删除标签成功");
    }
}
