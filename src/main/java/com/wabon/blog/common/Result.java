package com.wabon.blog.common;

import lombok.Data;

/**
 * @author 220419
 * @description
 * @date 2026/4/28
 */
@Data
public class Result<T> {
    private Integer code;
    private String message;
    private T data;
    private Result(Integer code, String message, T data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }
    public static <T> Result<T> success(T data) {
        return new Result<T>(200, "success", data);
    }
    public static <T> Result<T> success() {
        return success(null);
    }
    public static <T> Result<T> error(Integer code, String message) {
        return new Result<T>(code, message, null);
    }
    public static <T> Result<T> error(String message) {
        return error(500, message);
    }
}
