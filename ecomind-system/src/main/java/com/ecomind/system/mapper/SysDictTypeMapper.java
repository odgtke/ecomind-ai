package com.ecomind.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ecomind.system.domain.SysDictType;

import java.util.List;

/**
 * 字典类型Mapper
 */
public interface SysDictTypeMapper extends BaseMapper<SysDictType> {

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
    SysDictType checkDictTypeUnique(String dictType);

    /**
     * 新增字典类型
     */
    int insertDictType(SysDictType dictType);

    /**
     * 修改字典类型
     */
    int updateDictType(SysDictType dictType);

    /**
     * 删除字典类型
     */
    int deleteDictTypeById(Long dictId);

    /**
     * 批量删除字典类型
     */
    int deleteDictTypeByIds(Long[] dictIds);
}
