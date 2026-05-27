package com.ecomind.system.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ecomind.system.domain.SysPost;
import com.ecomind.system.mapper.SysPostMapper;
import com.ecomind.system.service.ISysPostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 岗位 业务层处理
 */
@Service
public class SysPostServiceImpl extends ServiceImpl<SysPostMapper, SysPost> implements ISysPostService {

    @Autowired
    private SysPostMapper postMapper;

    @Override
    public List<SysPost> selectPostList(SysPost post) {
        return postMapper.selectPostList(post);
    }

    @Override
    public List<SysPost> selectPostAll() {
        return postMapper.selectPostAll();
    }

    @Override
    public List<Long> selectPostListByUserId(Long userId) {
        return postMapper.selectPostListByUserId(userId);
    }

    @Override
    public SysPost selectPostById(Long postId) {
        return postMapper.selectPostById(postId);
    }

    @Override
    public boolean checkPostNameUnique(SysPost post) {
        Long postId = post.getPostId() == null ? -1L : post.getPostId();
        SysPost info = postMapper.checkPostNameUnique(post.getPostName());
        return info == null || info.getPostId().equals(postId);
    }

    @Override
    public boolean checkPostCodeUnique(SysPost post) {
        Long postId = post.getPostId() == null ? -1L : post.getPostId();
        SysPost info = postMapper.checkPostCodeUnique(post.getPostCode());
        return info == null || info.getPostId().equals(postId);
    }

    @Override
    public boolean insertPost(SysPost post) {
        return postMapper.insertPost(post) > 0;
    }

    @Override
    public boolean updatePost(SysPost post) {
        return postMapper.updatePost(post) > 0;
    }

    @Override
    public boolean deletePostByIds(Long[] postIds) {
        for (Long postId : postIds) {
            postMapper.deletePostById(postId);
        }
        return true;
    }
}
