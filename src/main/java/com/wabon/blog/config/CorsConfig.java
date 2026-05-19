package com.wabon.blog.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * @author 220419
 * @description
 * @date 2026/5/7
 */
@Configuration
@Profile("prod")
public class CorsConfig implements WebMvcConfigurer {
//    @Value("${cors.allowed-origins}")
//    private String allowedOrigins;
//    @Override
//    public void addCorsMappings(CorsRegistry registry) {
//        registry.addMapping("/api/**") // 允许所有路径
//                .allowedOrigins(allowedOrigins.split(","))  // 允许所有来源（生产环境应指定具体域名）
//                .allowedMethods("*")         // 允许所有方法（GET, POST, PUT, DELETE等）
//                .allowedHeaders("*")         // 允许所有请求头
//                .allowCredentials(true)      // 允许携带凭证（如Cookie）
//                .maxAge(3600);               // 预检请求缓存时间（秒）
//    }
}
