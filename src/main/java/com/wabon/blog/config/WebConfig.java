package com.wabon.blog.config;

import com.wabon.blog.interceptor.LoginInterceptor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.io.File;

/**
 * @author 220419
 * @description
 * @date 2026/4/29
 */
@Slf4j
@Configuration
public class WebConfig implements WebMvcConfigurer {
    @Autowired
    private LoginInterceptor loginInterceptor;
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(loginInterceptor)
                .addPathPatterns("/api/**") // 拦截所有/api/开头的请求
                .excludePathPatterns("/api/user/login")
                .excludePathPatterns("/api/user/register")
                .excludePathPatterns("/api/public/**")
                .excludePathPatterns("/api/tag/list")
                .excludePathPatterns("/api/tag/hot")
                .excludePathPatterns("/api/hot/view")
                .excludePathPatterns("/api/hot/like")
                .excludePathPatterns("/api/hot/hour/rank")
                .excludePathPatterns("/swagger-ui/**")
                .excludePathPatterns("/v3/**")
                .excludePathPatterns("/swagger-ui.html");
    }
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // 确保上传图片可以被访问
        String uploadPath = System.getProperty("user.dir") + File.separator + "uploads" + File.separator;
        log.info("图片存放路径：{}", uploadPath);
        registry.addResourceHandler("/uploads/**")
                .addResourceLocations("file:" + uploadPath);
    }
}
