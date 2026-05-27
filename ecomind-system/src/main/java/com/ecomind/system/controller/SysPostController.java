package com.ecomind.system.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ecomind.common.core.domain.R;
import com.ecomind.system.domain.SysPost;
import com.ecomind.system.service.ISysPostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 岗位信息
 */
@RestController
@RequestMapping("/system/post")
public class SysPostController {

    @Autowired
    private ISysPostService postService;

    /**
     * 获取岗位列表
     */
    @GetMapping("/list")
    public R<Page<SysPost>> list(SysPost post,
                                 @RequestParam(defaultValue = "1") Integer pageNum,
                                 @RequestParam(defaultValue = "10") Integer pageSize) {
        List<SysPost> list = postService.selectPostList(post);
        Page<SysPost> page = new Page<>(pageNum, pageSize);
        page.setRecords(list);
        page.setTotal(list.size());
        return R.ok(page);
    }

    /**
     * 根据岗位编号获取详细信息
     */
    @GetMapping(value = {"/", "/{postId}"})
    public R<SysPost> getInfo(@PathVariable(value = "postId", required = false) Long postId) {
        if (postId != null) {
            return R.ok(postService.selectPostById(postId));
        }
        return R.ok();
    }

    /**
     * 新增岗位
     */
    @PostMapping
    public R<Void> add(@RequestBody SysPost post) {
        if (!postService.checkPostNameUnique(post)) {
            return R.fail("新增岗位'" + post.getPostName() + "'失败，岗位名称已存在");
        }
        if (!postService.checkPostCodeUnique(post)) {
            return R.fail("新增岗位'" + post.getPostName() + "'失败，岗位编码已存在");
        }
        return postService.insertPost(post) ? R.ok("新增成功") : R.fail("新增失败");
    }

    /**
     * 修改岗位
     */
    @PutMapping
    public R<Void> edit(@RequestBody SysPost post) {
        if (!postService.checkPostNameUnique(post)) {
            return R.fail("修改岗位'" + post.getPostName() + "'失败，岗位名称已存在");
        }
        if (!postService.checkPostCodeUnique(post)) {
            return R.fail("修改岗位'" + post.getPostName() + "'失败，岗位编码已存在");
        }
        return postService.updatePost(post) ? R.ok("修改成功") : R.fail("修改失败");
    }

    /**
     * 删除岗位
     */
    @DeleteMapping("/{postIds}")
    public R<Void> remove(@PathVariable Long[] postIds) {
        return postService.deletePostByIds(postIds) ? R.ok("删除成功") : R.fail("删除失败");
    }
}
