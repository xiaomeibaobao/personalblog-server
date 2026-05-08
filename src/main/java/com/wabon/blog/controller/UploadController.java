package com.wabon.blog.controller;

import com.wabon.blog.common.Result;
import com.wabon.blog.service.FileService;
import com.wabon.blog.vo.FileUploadVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.Map;

/**
 * @author 220419
 * @description
 * @date 2026/5/7
 */
@Slf4j
@RestController
@RequestMapping("/api/upload")
public class UploadController {
    private final FileService fileService;
    @Value("${file.upload.dir:uploads/images/}")
    private String uploadDir;

    public UploadController(FileService fileService) {
        this.fileService = fileService;
    }

    @PostMapping("/image")
    public Result<FileUploadVO> uploadImage(MultipartFile file) {
        FileUploadVO vo = fileService.uploadImage(file);
        return Result.success(vo);
    }
}
