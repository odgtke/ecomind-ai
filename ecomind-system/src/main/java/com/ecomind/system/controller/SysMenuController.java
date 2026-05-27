package com.ecomind.system.controller;

import com.ecomind.common.core.domain.R;
import com.ecomind.system.domain.SysMenu;
import com.ecomind.system.service.ISysMenuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 菜单信息
 */
@RestController
@RequestMapping("/system/menu")
public class SysMenuController {

    @Autowired
    private ISysMenuService menuService;

    /**
     * 获取菜单列表
     */
    @GetMapping("/list")
    public R<List<SysMenu>> list(SysMenu menu) {
        List<SysMenu> menus = menuService.selectMenuList(menu);
        return R.ok(menus);
    }

    /**
     * 根据菜单编号获取详细信息
     */
    @GetMapping(value = {"/", "/{menuId}"})
    public R<SysMenu> getInfo(@PathVariable(value = "menuId", required = false) Long menuId) {
        if (menuId != null) {
            return R.ok(menuService.selectMenuById(menuId));
        }
        return R.ok();
    }

    /**
     * 获取菜单下拉树列表
     */
    @GetMapping("/treeselect")
    public R<List<SysMenu>> treeselect(SysMenu menu) {
        List<SysMenu> menus = menuService.selectMenuList(menu);
        return R.ok(menus);
    }

    /**
     * 根据角色查询菜单树列表
     */
    @GetMapping(value = "/roleMenuTreeselect/{roleId}")
    public R<List<Long>> roleMenuTreeselect(@PathVariable("roleId") Long roleId) {
        List<Long> menuIds = menuService.selectMenuListByRoleId(roleId, true);
        return R.ok(menuIds);
    }

    /**
     * 新增菜单
     */
    @PostMapping
    public R<Void> add(@RequestBody SysMenu menu) {
        return menuService.insertMenu(menu) ? R.ok("新增成功") : R.fail("新增失败");
    }

    /**
     * 修改菜单
     */
    @PutMapping
    public R<Void> edit(@RequestBody SysMenu menu) {
        return menuService.updateMenu(menu) ? R.ok("修改成功") : R.fail("修改失败");
    }

    /**
     * 删除菜单
     */
    @DeleteMapping("/{menuId}")
    public R<Void> remove(@PathVariable("menuId") Long menuId) {
        if (menuService.hasChildByMenuId(menuId)) {
            return R.fail("存在子菜单,不允许删除");
        }
        return menuService.deleteMenuById(menuId) ? R.ok("删除成功") : R.fail("删除失败");
    }
}
