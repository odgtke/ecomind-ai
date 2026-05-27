package com.ecomind.system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ecomind.system.domain.SysDictType;

import java.util.List;

/**
 * 字典类型 业务层
 */
public interface ISysDictTypeService extends IService<SysDictType> {

    /**
     * 查询字典类型列表
     */
    List<SysDictType> selectDictTypeList(SysDictType dictType);

    /**
     * 根据字典类型ID查询信息
     */
    SysDictType selectDictTypeById(Long dictId);

    /**
     * 根据类型查询信息
     */
    SysDictType selectDictTypeByType(String dictType);

    /**
     * 校验字典类型是否唯一
     */
    boolean checkDictTypeUnique(SysDictType dict);

    /**
     * 新增字典类型
     */
    boolean insertDictType(SysDictType dictType);

    /**
     * 修改字典类型
     */
    boolean updateDictType(SysDictType dictType);

    /**
     * 删除字典类型
     */
    boolean deleteDictTypeByIds(Long[] dictIds);
}
