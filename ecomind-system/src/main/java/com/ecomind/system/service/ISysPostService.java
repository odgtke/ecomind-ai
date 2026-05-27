package com.ecomind.system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ecomind.system.domain.SysPost;

import java.util.List;

/**
 * 岗位 业务层
 */
public interface ISysPostService extends IService<SysPost> {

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
    boolean checkPostNameUnique(SysPost post);

    /**
     * 校验岗位编码
     */
    boolean checkPostCodeUnique(SysPost post);

    /**
     * 新增岗位信息
     */
    boolean insertPost(SysPost post);

    /**
     * 修改岗位信息
     */
    boolean updatePost(SysPost post);

    /**
     * 删除岗位信息
     */
    boolean deletePostByIds(Long[] postIds);
}
