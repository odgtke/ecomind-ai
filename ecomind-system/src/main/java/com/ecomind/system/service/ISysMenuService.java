package com.ecomind.system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ecomind.system.domain.SysMenu;

import java.util.List;
import java.util.Set;

/**
 * 菜单 业务层
 */
public interface ISysMenuService extends IService<SysMenu> {

    /**
     * 查询系统菜单列表
     */
    List<SysMenu> selectMenuList(SysMenu menu);

    /**
     * 根据用户查询系统菜单列表
     */
    List<SysMenu> selectMenuListByUserId(SysMenu menu, Long userId);

    /**
     * 根据用户ID查询权限
     */
    Set<String> selectMenuPermsByUserId(Long userId);

    /**
     * 根据角色ID查询权限
     */
    Set<String> selectMenuPermsByRoleId(Long roleId);

    /**
     * 根据用户ID查询菜单树信息
     */
    List<SysMenu> selectMenuTreeByUserId(Long userId);

    /**
     * 查询所有菜单树信息
     */
    List<SysMenu> selectMenuTreeAll();

    /**
     * 根据角色ID查询菜单树信息
     */
    List<Long> selectMenuListByRoleId(Long roleId, Boolean menuCheckStrictly);

    /**
     * 根据菜单ID查询信息
     */
    SysMenu selectMenuById(Long menuId);

    /**
     * 是否存在菜单子节点
     */
    boolean hasChildByMenuId(Long menuId);

    /**
     * 新增菜单
     */
    boolean insertMenu(SysMenu menu);

    /**
     * 修改菜单
     */
    boolean updateMenu(SysMenu menu);

    /**
     * 删除菜单
     */
    boolean deleteMenuById(Long menuId);
}
