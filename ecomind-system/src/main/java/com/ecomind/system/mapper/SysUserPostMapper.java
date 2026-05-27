package com.ecomind.system.mapper;

import com.ecomind.system.domain.SysUserPost;

import java.util.List;

/**
 * 用户与岗位关联Mapper
 */
public interface SysUserPostMapper {

    /**
     * 通过用户ID删除用户和岗位关联
     */
    int deleteUserPostByUserId(Long userId);

    /**
     * 通过岗位ID查询岗位使用数量
     */
    int countUserPostById(Long postId);

    /**
     * 批量删除用户和岗位关联
     */
    int deleteUserPost(Long[] userIds);

    /**
     * 批量新增用户岗位信息
     */
    int batchUserPost(List<SysUserPost> list);
}
