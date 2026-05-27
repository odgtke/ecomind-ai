package com.ecomind.system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ecomind.system.domain.SysDept;

import java.util.List;

/**
 * 部门 业务层
 */
public interface ISysDeptService extends IService<SysDept> {

    /**
     * 查询部门管理数据
     */
    List<SysDept> selectDeptList(SysDept dept);

    /**
     * 根据角色ID查询部门树信息
     */
    List<Long> selectDeptListByRoleId(Long roleId, Boolean deptCheckStrictly);

    /**
     * 根据部门ID查询信息
     */
    SysDept selectDeptById(Long deptId);

    /**
     * 是否存在子节点
     */
    boolean hasChildByDeptId(Long deptId);

    /**
     * 查询部门是否存在用户
     */
    boolean checkDeptExistUser(Long deptId);

    /**
     * 校验部门名称是否唯一
     */
    boolean checkDeptNameUnique(SysDept dept);

    /**
     * 新增部门
     */
    boolean insertDept(SysDept dept);

    /**
     * 修改部门
     */
    boolean updateDept(SysDept dept);

    /**
     * 删除部门
     */
    boolean deleteDeptById(Long deptId);
}
