package com.wabon.blog.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * @author 220419
 * @description
 * @date 2026/4/28
 */
@Data
@Component
@ConfigurationProperties(prefix="jwt")
public class JwtConfig {
    /**
     * 密钥
     */
    private String secret;
    /**
     * Token过期时间
     */
    private Long expire;
}
