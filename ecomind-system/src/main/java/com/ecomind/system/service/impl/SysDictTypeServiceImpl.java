package com.ecomind.system.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ecomind.system.domain.SysDictType;
import com.ecomind.system.mapper.SysDictTypeMapper;
import com.ecomind.system.service.ISysDictTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 字典类型 业务层处理
 */
@Service
public class SysDictTypeServiceImpl extends ServiceImpl<SysDictTypeMapper, SysDictType> implements ISysDictTypeService {

    @Autowired
    private SysDictTypeMapper dictTypeMapper;

    @Override
    public List<SysDictType> selectDictTypeList(SysDictType dictType) {
        return dictTypeMapper.selectDictTypeList(dictType);
    }

    @Override
    public SysDictType selectDictTypeById(Long dictId) {
        return dictTypeMapper.selectDictTypeById(dictId);
    }

    @Override
    public SysDictType selectDictTypeByType(String dictType) {
        return dictTypeMapper.selectDictTypeByType(dictType);
    }

    @Override
    public boolean checkDictTypeUnique(SysDictType dict) {
        Long dictId = dict.getDictId() == null ? -1L : dict.getDictId();
        SysDictType info = dictTypeMapper.checkDictTypeUnique(dict.getDictType());
        return info == null || info.getDictId().equals(dictId);
    }

    @Override
    public boolean insertDictType(SysDictType dictType) {
        return dictTypeMapper.insertDictType(dictType) > 0;
    }

    @Override
    public boolean updateDictType(SysDictType dictType) {
        return dictTypeMapper.updateDictType(dictType) > 0;
    }

    @Override
    public boolean deleteDictTypeByIds(Long[] dictIds) {
        for (Long dictId : dictIds) {
            dictTypeMapper.deleteDictTypeById(dictId);
        }
        return true;
    }
}
