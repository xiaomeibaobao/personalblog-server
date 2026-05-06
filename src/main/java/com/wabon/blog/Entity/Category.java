package com.wabon.blog.Entity;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author 220419
 * @description
 * @date 2026/4/28
 */
@Data
public class Category {
    private Integer id;
    private String name;
    private LocalDateTime create_time;
}
