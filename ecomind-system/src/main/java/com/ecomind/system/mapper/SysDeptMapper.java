package com.ecomind.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ecomind.system.domain.SysDept;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 部门管理Mapper
 */
public interface SysDeptMapper extends BaseMapper<SysDept> {

    /**
     * 查询部门管理数据
     */
    List<SysDept> selectDeptList(SysDept dept);

    /**
     * 根据角色ID查询部门树信息
     */
    List<Long> selectDeptListByRoleId(@Param("roleId") Long roleId, @Param("deptCheckStrictly") Boolean deptCheckStrictly);

    /**
     * 根据部门ID查询信息
     */
    SysDept selectDeptById(Long deptId);

    /**
     * 根据ID查询所有子部门
     */
    List<SysDept> selectChildrenDeptById(Long deptId);

    /**
     * 是否存在子节点
     */
    int hasChildByDeptId(Long deptId);

    /**
     * 查询部门是否存在用户
     */
    int checkDeptExistUser(Long deptId);

    /**
     * 校验部门名称是否唯一
     */
    SysDept checkDeptNameUnique(@Param("deptName") String deptName, @Param("parentId") Long parentId);

    /**
     * 新增部门信息
     */
    int insertDept(SysDept dept);

    /**
     * 修改部门信息
     */
    int updateDept(SysDept dept);

    /**
     * 修改所在部门的父级部门状态
     */
    int updateDeptStatusNormal(Long[] deptIds);

    /**
     * 删除部门管理信息
     */
    int deleteDeptById(Long deptId);
}
