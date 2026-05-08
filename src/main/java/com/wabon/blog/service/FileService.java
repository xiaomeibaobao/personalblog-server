package com.wabon.blog.service;

import com.wabon.blog.exception.BusinessException;
import com.wabon.blog.vo.FileUploadVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

/**
 * @author 220419
 * @description
 * @date 2026/5/8
 */
@Slf4j
@Service
public class FileService {
    private final String uploadDir = System.getProperty("user.dir") + File.separator + "uploads";;
    // 允许上传图片类型
    private static final List<String> ALLOWED_TYPES = Arrays.asList("image/jpeg", "image/png", "image/gif", "iamge/webp");
    // 最大文件大小 10MB
    private static final long MAX_FILE_SIZE = 10 * 1024 * 1024;
    public FileUploadVO uploadImage(MultipartFile file) {
        validateFileName(file);
        log.info("存放图片路径：{}", uploadDir);
        try {
            String originalFilename = file.getOriginalFilename();
            String extension = getFileExtension(originalFilename);
            String newFilename = UUID.randomUUID().toString() + extension;
            saveToLocal(file, newFilename);
            String url = "/uploads/" + newFilename;
            return FileUploadVO.builder()
                    .originalFilename(originalFilename)
                    .newName(newFilename)
                    .url(url)
                    .size(file.getSize())
                    .build();
        } catch (Exception e) {
            throw new BusinessException(400, "图片上传失败");
        }
    }
    public void saveToLocal(MultipartFile file, String newFilename) throws Exception {
        File dir = new File(uploadDir);
        if(!dir.exists()) {
            boolean mkdirs = dir.mkdirs();
            if(!mkdirs) {
                throw new BusinessException(400, "创建保存图片目录失败");
            } else {
                log.info("创建上传目录：{}", uploadDir);
            }
        }
        File destFile = new File(dir, newFilename);
        file.transferTo(destFile);
    }
    public String getFileExtension(String originalFilename) {
        int lastIndex = originalFilename.lastIndexOf(".");
        if(lastIndex == -1) {
            return "";
        }
        return originalFilename.substring(lastIndex);
    }
    public void validateFileName(MultipartFile file) {
        if(file == null || file.isEmpty()) {
            throw new BusinessException(400, "请选择要上传的图片");
        }
        if(file.getSize() > MAX_FILE_SIZE) {
            throw new BusinessException(400, "图片大小不能超过10MB");
        }
        String contentType  = file.getContentType();
        if(!ALLOWED_TYPES.contains(contentType)) {
            throw new BusinessException(400, "不支持的图片格式，只支持JPG、PNG、GIF、WEBP");
        }
        String originalFilename = file.getOriginalFilename();
        if(originalFilename == null || originalFilename.contains("..") || originalFilename.contains("/") || originalFilename.contains("\\")) {
            throw new BusinessException(400, "文件名包含非法字符");
        }
    }
}
