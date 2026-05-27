package com.ecomind.system.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ecomind.system.domain.SysMenu;
import com.ecomind.system.mapper.SysMenuMapper;
import com.ecomind.system.mapper.SysRoleMenuMapper;
import com.ecomind.system.service.ISysMenuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

/**
 * 菜单 业务层处理
 */
@Service
public class SysMenuServiceImpl extends ServiceImpl<SysMenuMapper, SysMenu> implements ISysMenuService {

    @Autowired
    private SysMenuMapper menuMapper;

    @Autowired
    private SysRoleMenuMapper roleMenuMapper;

    @Override
    public List<SysMenu> selectMenuList(SysMenu menu) {
        return menuMapper.selectMenuList(menu);
    }

    @Override
    public List<SysMenu> selectMenuListByUserId(SysMenu menu, Long userId) {
        if (userId != null && userId == 1L) {
            return menuMapper.selectMenuList(menu);
        }
        return menuMapper.selectMenuListByUserId(menu, userId);
    }

    @Override
    public Set<String> selectMenuPermsByUserId(Long userId) {
        List<String> perms = menuMapper.selectMenuPermsByUserId(userId);
        return new HashSet<>(perms);
    }

    @Override
    public Set<String> selectMenuPermsByRoleId(Long roleId) {
        List<String> perms = menuMapper.selectMenuPermsByRoleId(roleId);
        return new HashSet<>(perms);
    }

    @Override
    public List<SysMenu> selectMenuTreeByUserId(Long userId) {
        List<SysMenu> menus;
        if (userId != null && userId == 1L) {
            menus = menuMapper.selectMenuTreeAll();
        } else {
            menus = menuMapper.selectMenuTreeByUserId(userId);
        }
        return getChildPerms(menus, 0);
    }

    @Override
    public List<SysMenu> selectMenuTreeAll() {
        List<SysMenu> menus = menuMapper.selectMenuTreeAll();
        return getChildPerms(menus, 0);
    }

    @Override
    public List<Long> selectMenuListByRoleId(Long roleId, Boolean menuCheckStrictly) {
        return menuMapper.selectMenuListByRoleId(roleId, menuCheckStrictly);
    }

    @Override
    public SysMenu selectMenuById(Long menuId) {
        return menuMapper.selectMenuById(menuId);
    }

    @Override
    public boolean hasChildByMenuId(Long menuId) {
        return menuMapper.hasChildByMenuId(menuId) > 0;
    }

    @Override
    public boolean insertMenu(SysMenu menu) {
        return menuMapper.insertMenu(menu) > 0;
    }

    @Override
    public boolean updateMenu(SysMenu menu) {
        return menuMapper.updateMenu(menu) > 0;
    }

    @Override
    public boolean deleteMenuById(Long menuId) {
        return menuMapper.deleteMenuById(menuId) > 0;
    }

    /**
     * 获取路由地址
     */
    public String getRouteName(SysMenu menu) {
        String routerName = menu.getRouteName();
        if (routerName != null && !routerName.isEmpty()) {
            return routerName;
        }
        return menu.getPath();
    }

    /**
     * 根据父节点的ID获取所有子节点
     */
    public List<SysMenu> getChildPerms(List<SysMenu> list, int parentId) {
        List<SysMenu> returnList = new ArrayList<>();
        for (SysMenu t : list) {
            if (t.getParentId() != null && t.getParentId() == parentId) {
                recursionFn(list, t);
                returnList.add(t);
            }
        }
        return returnList;
    }

    /**
     * 递归列表
     */
    private void recursionFn(List<SysMenu> list, SysMenu t) {
        List<SysMenu> childList = getChildList(list, t);
        t.setChildren(childList);
        for (SysMenu tChild : childList) {
            if (hasChild(list, tChild)) {
                recursionFn(list, tChild);
            }
        }
    }

    /**
     * 得到子节点列表
     */
    private List<SysMenu> getChildList(List<SysMenu> list, SysMenu t) {
        List<SysMenu> tlist = new ArrayList<>();
        for (SysMenu n : list) {
            if (n.getParentId() != null && n.getParentId().longValue() == t.getMenuId().longValue()) {
                tlist.add(n);
            }
        }
        return tlist;
    }

    /**
     * 判断是否有子节点
     */
    private boolean hasChild(List<SysMenu> list, SysMenu t) {
        return getChildList(list, t).size() > 0;
    }
}
