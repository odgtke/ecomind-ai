package com.ecomind.system.mapper;

import com.ecomind.system.domain.SysRoleMenu;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 角色与菜单关联Mapper
 */
public interface SysRoleMenuMapper {

    /**
     * 查询菜单使用数量
     */
    int checkMenuExistRole(Long menuId);

    /**
     * 通过角色ID删除角色和菜单关联
     */
    int deleteRoleMenuByRoleId(Long roleId);

    /**
     * 批量删除角色菜单关联信息
     */
    int deleteRoleMenu(Long[] roleIds);

    /**
     * 批量新增角色菜单信息
     */
    int batchRoleMenu(List<SysRoleMenu> list);
}
