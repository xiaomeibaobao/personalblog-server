package com.wabon.blog.common;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author 220419
 * @description
 * @date 2026/4/28
 */
@Data
@Schema(description = "统一响应结果")
public class Result<T> {
    @Schema(description = "状态码：200成功，4XX客户端错误，", example = "200")
    private Integer code;
    @Schema(description = "提示信息")
    private String message;
    @Schema(description = "响应数据")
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
