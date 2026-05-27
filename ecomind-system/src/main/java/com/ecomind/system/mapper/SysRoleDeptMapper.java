package com.ecomind.system.mapper;

import com.ecomind.system.domain.SysRoleDept;

import java.util.List;

/**
 * 角色与部门关联Mapper
 */
public interface SysRoleDeptMapper {

    /**
     * 通过角色ID删除角色和部门关联
     */
    int deleteRoleDeptByRoleId(Long roleId);

    /**
     * 批量删除角色部门关联信息
     */
    int deleteRoleDept(Long[] roleIds);

    /**
     * 批量新增角色部门信息
     */
    int batchRoleDept(List<SysRoleDept> list);
}
