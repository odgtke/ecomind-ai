package com.ecomind.system.controller;

import com.ecomind.common.core.domain.R;
import com.ecomind.system.domain.SysDept;
import com.ecomind.system.service.ISysDeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 部门信息
 */
@RestController
@RequestMapping("/system/dept")
public class SysDeptController {

    @Autowired
    private ISysDeptService deptService;

    /**
     * 获取部门列表
     */
    @GetMapping("/list")
    public R<List<SysDept>> list(SysDept dept) {
        List<SysDept> depts = deptService.selectDeptList(dept);
        return R.ok(depts);
    }

    /**
     * 根据部门编号获取详细信息
     */
    @GetMapping(value = {"/", "/{deptId}"})
    public R<SysDept> getInfo(@PathVariable(value = "deptId", required = false) Long deptId) {
        if (deptId != null) {
            return R.ok(deptService.selectDeptById(deptId));
        }
        return R.ok();
    }

    /**
     * 获取部门下拉树列表
     */
    @GetMapping("/treeselect")
    public R<List<SysDept>> treeselect(SysDept dept) {
        List<SysDept> depts = deptService.selectDeptList(dept);
        return R.ok(depts);
    }

    /**
     * 新增部门
     */
    @PostMapping
    public R<Void> add(@RequestBody SysDept dept) {
        if (!deptService.checkDeptNameUnique(dept)) {
            return R.fail("新增部门'" + dept.getDeptName() + "'失败，部门名称已存在");
        }
        return deptService.insertDept(dept) ? R.ok("新增成功") : R.fail("新增失败");
    }

    /**
     * 修改部门
     */
    @PutMapping
    public R<Void> edit(@RequestBody SysDept dept) {
        if (!deptService.checkDeptNameUnique(dept)) {
            return R.fail("修改部门'" + dept.getDeptName() + "'失败，部门名称已存在");
        }
        return deptService.updateDept(dept) ? R.ok("修改成功") : R.fail("修改失败");
    }

    /**
     * 删除部门
     */
    @DeleteMapping("/{deptId}")
    public R<Void> remove(@PathVariable("deptId") Long deptId) {
        if (deptService.hasChildByDeptId(deptId)) {
            return R.fail("存在下级部门,不允许删除");
        }
        if (deptService.checkDeptExistUser(deptId)) {
            return R.fail("部门存在用户,不允许删除");
        }
        return deptService.deleteDeptById(deptId) ? R.ok("删除成功") : R.fail("删除失败");
    }
}
