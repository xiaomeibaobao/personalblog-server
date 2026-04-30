package com.wabon.blog.exception;

import lombok.Getter;

/**
 * @author 220419
 * @description
 * @date 2026/4/28
 */
@Getter
public class BusinessException extends RuntimeException{
    private final Integer code;
    public BusinessException(Integer code, String message) {
        super(message);
        this.code = code;
    }
    public BusinessException(String message) {
        this(500, message);
    }
}
