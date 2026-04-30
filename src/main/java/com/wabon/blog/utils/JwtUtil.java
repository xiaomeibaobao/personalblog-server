package com.wabon.blog.utils;

import com.wabon.blog.config.JwtConfig;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwt;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Date;

@Slf4j
@Component
public class JwtUtil {
    private static JwtConfig jwtConfig;
    @Autowired
    public void setJwtConfig(JwtConfig config) {
        jwtConfig = config;
    }
    public static String generateToken(Integer userId, String username) {
        Date now = new Date();
        Date exprire = new Date(now.getTime() + jwtConfig.getExpire());
        return Jwts.builder()
                .setSubject(String.valueOf(userId))
                .claim("username", username)
                .setIssuedAt(now)
                .setExpiration(exprire)
                .signWith(SignatureAlgorithm.HS256, jwtConfig.getSecret())
                .compact();
    }
    public static boolean verify(String token) {
        try {
            getClaims(token);
            return true;
        } catch(Exception e) {
            return false;
        }
    }
    public static String getUsername(String token) {
        Claims claims = getClaims(token);
        return (String) claims.get("username");
    }
    public static Integer getUserId(String token) {
        Claims claims = getClaims(token);
        return Integer.parseInt(claims.getSubject());
    }
    public static Claims getClaims(String token) {
        return Jwts.parser()
                .setSigningKey(jwtConfig.getSecret())
                .parseClaimsJws(token)
                .getBody();
    }
    @PostConstruct
    public void init() {
        log.info("JWT 配置加载成功：secret={}, expire={}",
                jwtConfig.getSecret(), jwtConfig.getExpire());
    }
}