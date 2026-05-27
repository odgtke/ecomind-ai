package com.ecomind.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ecomind.system.domain.SysPost;

import java.util.List;

/**
 * 岗位信息Mapper
 */
public interface SysPostMapper extends BaseMapper<SysPost> {

    /**
     * 查询岗位数据集合
     */
    List<SysPost> selectPostList(SysPost post);

    /**
     * 查询所有岗位
     */
    List<SysPost> selectPostAll();

    /**
     * 根据用户ID获取岗位选择框列表
     */
    List<Long> selectPostListByUserId(Long userId);

    /**
     * 通过岗位ID查询岗位信息
     */
    SysPost selectPostById(Long postId);

    /**
     * 校验岗位名称
     */
    SysPost checkPostNameUnique(String postName);

    /**
     * 校验岗位编码
     */
    SysPost checkPostCodeUnique(String postCode);

    /**
     * 新增岗位信息
     */
    int insertPost(SysPost post);

    /**
     * 修改岗位信息
     */
    int updatePost(SysPost post);

    /**
     * 删除岗位信息
     */
    int deletePostById(Long postId);

    /**
     * 批量删除岗位信息
     */
    int deletePostByIds(Long[] postIds);
}
