package com.ecomind.system.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ecomind.system.domain.SysDictData;
import com.ecomind.system.mapper.SysDictDataMapper;
import com.ecomind.system.service.ISysDictDataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 字典数据 业务层处理
 */
@Service
public class SysDictDataServiceImpl extends ServiceImpl<SysDictDataMapper, SysDictData> implements ISysDictDataService {

    @Autowired
    private SysDictDataMapper dictDataMapper;

    @Override
    public List<SysDictData> selectDictDataByType(String dictType) {
        return dictDataMapper.selectDictDataByType(dictType);
    }

    @Override
    public SysDictData selectDictData(String dictType, String dictValue) {
        return dictDataMapper.selectDictData(dictType, dictValue);
    }

    @Override
    public List<SysDictData> selectDictDataList(SysDictData dictData) {
        return dictDataMapper.selectDictDataList(dictData);
    }

    @Override
    public SysDictData selectDictDataById(Long dictCode) {
        return dictDataMapper.selectDictDataById(dictCode);
    }

    @Override
    public boolean insertDictData(SysDictData dictData) {
        return dictDataMapper.insertDictData(dictData) > 0;
    }

    @Override
    public boolean updateDictData(SysDictData dictData) {
        return dictDataMapper.updateDictData(dictData) > 0;
    }

    @Override
    public boolean deleteDictDataByIds(Long[] dictCodes) {
        for (Long dictCode : dictCodes) {
            dictDataMapper.deleteDictDataById(dictCode);
        }
        return true;
    }
}
