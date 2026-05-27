package com.ecomind.system.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ecomind.common.core.domain.R;
import com.ecomind.system.domain.SysUser;
import com.ecomind.system.service.ISysDeptService;
import com.ecomind.system.service.ISysPostService;
import com.ecomind.system.service.ISysRoleService;
import com.ecomind.system.service.ISysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 用户信息
 */
@RestController
@RequestMapping("/system/user")
public class SysUserController {

    @Autowired
    private ISysUserService userService;

    @Autowired
    private ISysRoleService roleService;

    @Autowired
    private ISysDeptService deptService;

    @Autowired
    private ISysPostService postService;

    /**
     * 获取用户列表
     */
    @GetMapping("/list")
    public R<Page<SysUser>> list(SysUser user,
                                 @RequestParam(defaultValue = "1") Integer pageNum,
                                 @RequestParam(defaultValue = "10") Integer pageSize) {
        List<SysUser> list = userService.selectUserList(user);
        Page<SysUser> page = new Page<>(pageNum, pageSize);
        page.setRecords(list);
        page.setTotal(list.size());
        return R.ok(page);
    }

    /**
     * 根据用户编号获取详细信息
     */
    @GetMapping(value = {"/", "/{userId}"})
    public R<Map<String, Object>> getInfo(@PathVariable(value = "userId", required = false) Long userId) {
        Map<String, Object> result = new HashMap<>();
        result.put("roles", roleService.selectRoleAll());
        result.put("posts", postService.selectPostAll());
        if (userId != null) {
            SysUser sysUser = userService.selectUserById(userId);
            result.put("data", sysUser);
        }
        return R.ok(result);
    }

    /**
     * 新增用户
     */
    @PostMapping
    public R<Void> add(@RequestBody SysUser user) {
        if (!userService.checkUserNameUnique(user)) {
            return R.fail("新增用户'" + user.getUserName() + "'失败，登录账号已存在");
        }
        return userService.insertUser(user) ? R.ok("新增成功") : R.fail("新增失败");
    }

    /**
     * 修改用户
     */
    @PutMapping
    public R<Void> edit(@RequestBody SysUser user) {
        if (!userService.checkUserNameUnique(user)) {
            return R.fail("修改用户'" + user.getUserName() + "'失败，登录账号已存在");
        }
        return userService.updateUser(user) ? R.ok("修改成功") : R.fail("修改失败");
    }

    /**
     * 删除用户
     */
    @DeleteMapping("/{userIds}")
    public R<Void> remove(@PathVariable Long[] userIds) {
        return userService.deleteUserByIds(userIds) ? R.ok("删除成功") : R.fail("删除失败");
    }

    /**
     * 重置密码
     */
    @PutMapping("/resetPwd")
    public R<Void> resetPwd(@RequestBody SysUser user) {
        return userService.resetPwd(user) ? R.ok("重置成功") : R.fail("重置失败");
    }

    /**
     * 状态修改
     */
    @PutMapping("/changeStatus")
    public R<Void> changeStatus(@RequestBody SysUser user) {
        return userService.updateUserStatus(user) ? R.ok("修改成功") : R.fail("修改失败");
    }
}
