package com.wabon.blog.Entity;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author 220419
 * @description
 * @date 2026/5/13
 */
@Data
public class Tag {
    private Integer id;
    private String name;
    private Integer useCount;
    private LocalDateTime createTime;
}
