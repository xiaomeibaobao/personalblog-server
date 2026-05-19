package com.wabon.blog.service;

import com.wabon.blog.entity.Tag;
import com.wabon.blog.dto.TagDTO;
import com.wabon.blog.exception.BusinessException;
import com.wabon.blog.mapper.ArticleTagMapper;
import com.wabon.blog.mapper.TagMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StopWatch;

import java.util.ArrayList;
import java.util.List;

/**
 * @author 220419
 * @description
 * @date 2026/5/14
 */
@Slf4j
@Service
public class TagService {
    @Autowired
    private TagMapper tagMapper;
    @Autowired
    private ArticleTagMapper articleTagMapper;
    // 获取所有标签
    public List<Tag> getAllTags() {
        return tagMapper.getAllTags();
    }
    // 获取热门标签
    public List<Tag> getHotTags() {
        return tagMapper.getHotTags();
    }
    // 获取标签详情
    public Tag getTagById(Integer id) {
        Tag tag = tagMapper.getTagById(id);
        if (tag == null) {
            throw new BusinessException(404, "标签不存在");
        }
        return tag;
    }
    // 新增标签
    @Transactional
    public Integer addTag(TagDTO tagDTO) {
        Tag tag = tagMapper.getTagByName(tagDTO.getName());
        if (tag != null) {
            throw new BusinessException(400, "标签已存在");
        }
        Tag newTag = new Tag();
        newTag.setName(tagDTO.getName());
        Integer idx = tagMapper.addTag(newTag);
        if(idx <= 0) {
            throw new BusinessException("标签新增失败");
        }
        log.info("新增标签成功：{}", newTag.getName());
        return newTag.getId();
    }
    // 更新标签
    @Transactional
    public void updateTag(TagDTO tagDTO) {
        Integer id = tagDTO.getId();
        Tag oldTag = tagMapper.getTagById(id);
        if (oldTag == null) {
            throw new BusinessException(404, "标签不存在");
        }
        Tag tag1 = tagMapper.getTagByName(tagDTO.getName());
        if(tag1 != null && tag1.getId() != id) {
            throw new BusinessException(400, "标签名称已重复");
        }
        Tag target = new Tag();
        target.setId(id);
        target.setName(tagDTO.getName());
        int idx = tagMapper.update(target);
        if(idx <= 0) {
            throw new BusinessException("更新标签失败");
        }
    }
    // 删除标签
    @Transactional
    public void deleteTag(Integer id) {
        Tag tag = tagMapper.getTagById(id);
        if (tag == null) {
            throw new BusinessException(404, "标签不存在");
        }
        int articleCount = articleTagMapper.getArticleCountByTagId(id);
        if(articleCount > 0) {
            throw new BusinessException(400, "该标签下还有文章，无法删除");
        }
        int idx = tagMapper.deleteById(id);
        if(idx <= 0) {
            throw new BusinessException("删除标签失败");
        }
        log.info("标签删除成功：{}", tag.getName());
    }
    // 批量新增标签
    public List<Integer> batchInsertTag(List<String> tagNames) {
        if(tagNames == null || tagNames.size() == 0) {
            return new ArrayList<Integer>();
        }
        List<Integer> resultIds = new ArrayList<>();
//        StopWatch stopWatch = new StopWatch();
//        stopWatch.start("循环插入");
//        for(String tagName : tagNames) {
//            Tag tag = new Tag();
//            tag.setName(tagName);
//            tagMapper.addTag(tag);
//        }
//        tagMapper.batchInsert(tagNames);
//        stopWatch.stop();
//        log.info(stopWatch.prettyPrint());
        for (String name : tagNames) {
            if(name == null || name.length() == 0) {
                continue;
            }
            name = name.trim();
            Tag tag = tagMapper.getTagByName(name);
            if (tag != null) {
                resultIds.add(tag.getId());
                log.debug("标签已存在：{}，ID:{}", tag.getName(), tag.getId());
            } else {
                Tag newTag = new Tag();
                newTag.setName(name);
                tagMapper.addTag(newTag);
                resultIds.add(newTag.getId());
                log.debug("新增标签：{}，ID:{}", name, newTag.getId());
            }
        }
        return resultIds;
    }
    // 批量删除标签
    public void batchDeleteTag(List<Integer> tagIds) {
        if(tagIds == null || tagIds.size() == 0) {
            throw new BusinessException(400, "请选择要删除的标签");
        }
        tagMapper.batchDelete(tagIds);
    }
}
