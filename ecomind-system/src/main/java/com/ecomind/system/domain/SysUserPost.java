package com.ecomind.system.domain;

import lombok.Data;

import java.io.Serializable;

/**
 * 用户与岗位关联表
 */
@Data
public class SysUserPost implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 用户ID */
    private Long userId;

    /** 岗位ID */
    private Long postId;
}
