package com.ecomind.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ecomind.system.domain.SysUser;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 用户信息Mapper
 */
public interface SysUserMapper extends BaseMapper<SysUser> {

    /**
     * 查询用户列表
     */
    List<SysUser> selectUserList(SysUser user);

    /**
     * 根据条件查询用户
     */
    SysUser selectUserByUserName(String userName);

    /**
     * 根据用户ID查询用户
     */
    SysUser selectUserById(Long userId);

    /**
     * 校验用户名称是否唯一
     */
    SysUser checkUserNameUnique(String userName);

    /**
     * 校验手机号码是否唯一
     */
    SysUser checkPhoneUnique(String phonenumber);

    /**
     * 校验email是否唯一
     */
    SysUser checkEmailUnique(String email);

    /**
     * 新增用户
     */
    int insertUser(SysUser user);

    /**
     * 修改用户
     */
    int updateUser(SysUser user);

    /**
     * 删除用户
     */
    int deleteUserById(Long userId);

    /**
     * 批量删除用户
     */
    int deleteUserByIds(Long[] userIds);

    /**
     * 修改用户密码
     */
    int resetPwd(SysUser user);

    /**
     * 修改用户状态
     */
    int updateUserStatus(SysUser user);

    /**
     * 更新登录信息
     */
    int updateLoginInfo(SysUser user);
}
