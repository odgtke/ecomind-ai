package com.ecomind.system.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ecomind.common.core.domain.R;
import com.ecomind.system.domain.SysRole;
import com.ecomind.system.service.ISysRoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 角色信息
 */
@RestController
@RequestMapping("/system/role")
public class SysRoleController {

    @Autowired
    private ISysRoleService roleService;

    /**
     * 获取角色列表
     */
    @GetMapping("/list")
    public R<Page<SysRole>> list(SysRole role,
                                 @RequestParam(defaultValue = "1") Integer pageNum,
                                 @RequestParam(defaultValue = "10") Integer pageSize) {
        List<SysRole> list = roleService.selectRoleList(role);
        Page<SysRole> page = new Page<>(pageNum, pageSize);
        page.setRecords(list);
        page.setTotal(list.size());
        return R.ok(page);
    }

    /**
     * 根据角色编号获取详细信息
     */
    @GetMapping(value = {"/", "/{roleId}"})
    public R<SysRole> getInfo(@PathVariable(value = "roleId", required = false) Long roleId) {
        if (roleId != null) {
            return R.ok(roleService.selectRoleById(roleId));
        }
        return R.ok();
    }

    /**
     * 新增角色
     */
    @PostMapping
    public R<Void> add(@RequestBody SysRole role) {
        if (!roleService.checkRoleNameUnique(role)) {
            return R.fail("新增角色'" + role.getRoleName() + "'失败，角色名称已存在");
        }
        if (!roleService.checkRoleKeyUnique(role)) {
            return R.fail("新增角色'" + role.getRoleName() + "'失败，角色权限已存在");
        }
        return roleService.insertRole(role) ? R.ok("新增成功") : R.fail("新增失败");
    }

    /**
     * 修改角色
     */
    @PutMapping
    public R<Void> edit(@RequestBody SysRole role) {
        if (!roleService.checkRoleNameUnique(role)) {
            return R.fail("修改角色'" + role.getRoleName() + "'失败，角色名称已存在");
        }
        if (!roleService.checkRoleKeyUnique(role)) {
            return R.fail("修改角色'" + role.getRoleName() + "'失败，角色权限已存在");
        }
        return roleService.updateRole(role) ? R.ok("修改成功") : R.fail("修改失败");
    }

    /**
     * 删除角色
     */
    @DeleteMapping("/{roleIds}")
    public R<Void> remove(@PathVariable Long[] roleIds) {
        return roleService.deleteRoleByIds(roleIds) ? R.ok("删除成功") : R.fail("删除失败");
    }

    /**
     * 获取角色选择框列表
     */
    @GetMapping("/optionselect")
    public R<List<SysRole>> optionselect() {
        return R.ok(roleService.selectRoleAll());
    }
}
