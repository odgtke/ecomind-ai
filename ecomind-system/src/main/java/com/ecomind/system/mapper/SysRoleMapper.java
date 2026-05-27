package com.ecomind.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ecomind.system.domain.SysRole;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 角色信息Mapper
 */
public interface SysRoleMapper extends BaseMapper<SysRole> {

    /**
     * 查询角色列表
     */
    List<SysRole> selectRoleList(SysRole role);

    /**
     * 根据用户ID查询角色
     */
    List<SysRole> selectRolesByUserId(Long userId);

    /**
     * 根据用户ID查询角色权限
     */
    List<String> selectRolePermissionByUserId(Long userId);

    /**
     * 查询所有角色
     */
    List<SysRole> selectRoleAll();

    /**
     * 根据角色ID查询角色
     */
    SysRole selectRoleById(Long roleId);

    /**
     * 校验角色名称是否唯一
     */
    SysRole checkRoleNameUnique(String roleName);

    /**
     * 校验角色权限是否唯一
     */
    SysRole checkRoleKeyUnique(String roleKey);

    /**
     * 新增角色
     */
    int insertRole(SysRole role);

    /**
     * 修改角色
     */
    int updateRole(SysRole role);

    /**
     * 删除角色
     */
    int deleteRoleById(Long roleId);

    /**
     * 批量删除角色
     */
    int deleteRoleByIds(Long[] roleIds);
}
