package com.ecomind.system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ecomind.system.domain.SysDictData;

import java.util.List;

/**
 * 字典数据 业务层
 */
public interface ISysDictDataService extends IService<SysDictData> {

    /**
     * 根据字典类型查询字典数据
     */
    List<SysDictData> selectDictDataByType(String dictType);

    /**
     * 根据字典类型和字典键值查询字典数据信息
     */
    SysDictData selectDictData(String dictType, String dictValue);

    /**
     * 查询字典数据列表
     */
    List<SysDictData> selectDictDataList(SysDictData dictData);

    /**
     * 根据字典数据ID查询信息
     */
    SysDictData selectDictDataById(Long dictCode);

    /**
     * 新增字典数据
     */
    boolean insertDictData(SysDictData dictData);

    /**
     * 修改字典数据
     */
    boolean updateDictData(SysDictData dictData);

    /**
     * 删除字典数据
     */
    boolean deleteDictDataByIds(Long[] dictCodes);
}
