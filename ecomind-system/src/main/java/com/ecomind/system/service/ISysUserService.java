package com.ecomind.system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ecomind.system.domain.SysUser;

import java.util.List;

/**
 * 用户 业务层
 */
public interface ISysUserService extends IService<SysUser> {

    /**
     * 查询用户列表
     */
    List<SysUser> selectUserList(SysUser user);

    /**
     * 根据用户名查询用户
     */
    SysUser selectUserByUserName(String userName);

    /**
     * 根据用户ID查询用户
     */
    SysUser selectUserById(Long userId);

    /**
     * 校验用户名称是否唯一
     */
    boolean checkUserNameUnique(SysUser user);

    /**
     * 校验手机号码是否唯一
     */
    boolean checkPhoneUnique(SysUser user);

    /**
     * 校验email是否唯一
     */
    boolean checkEmailUnique(SysUser user);

    /**
     * 新增用户
     */
    boolean insertUser(SysUser user);

    /**
     * 修改用户
     */
    boolean updateUser(SysUser user);

    /**
     * 删除用户
     */
    boolean deleteUserByIds(Long[] userIds);

    /**
     * 重置密码
     */
    boolean resetPwd(SysUser user);

    /**
     * 修改用户状态
     */
    boolean updateUserStatus(SysUser user);

    /**
     * 更新登录信息
     */
    boolean updateLoginInfo(SysUser user);
}
