package com.ecomind.common.core.exception;

import lombok.Getter;

/**
 * 基础异常类
 */
@Getter
public class BaseException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    /**
     * 所属模块
     */
    private String module;

    /**
     * 错误码
     */
    private int code;

    /**
     * 错误参数
     */
    private Object[] args;

    public BaseException(String module, int code, Object[] args, String defaultMessage) {
        super(defaultMessage);
        this.module = module;
        this.code = code;
        this.args = args;
    }

    public BaseException(String module, String defaultMessage) {
        this(module, 500, null, defaultMessage);
    }

    public BaseException(String defaultMessage) {
        this(null, 500, null, defaultMessage);
    }

    public BaseException(String message, Throwable cause) {
        super(message, cause);
    }
}
