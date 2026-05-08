package com.wabon.blog.vo;

import lombok.Builder;
import lombok.Data;

/**
 * @author 220419
 * @description
 * @date 2026/5/8
 */
@Data
@Builder
public class FileUploadVO {
    private String originalFilename;
    private String newName;
    private String url;
    private Long size;
}
