package com.ecomind.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ecomind.system.domain.SysDictData;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 字典数据Mapper
 */
public interface SysDictDataMapper extends BaseMapper<SysDictData> {

    /**
     * 根据字典类型查询字典数据
     */
    List<SysDictData> selectDictDataByType(String dictType);

    /**
     * 根据字典类型和字典键值查询字典数据信息
     */
    SysDictData selectDictData(@Param("dictType") String dictType, @Param("dictValue") String dictValue);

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
    int insertDictData(SysDictData dictData);

    /**
     * 修改字典数据
     */
    int updateDictData(SysDictData dictData);

    /**
     * 删除字典数据
     */
    int deleteDictDataById(Long dictCode);

    /**
     * 批量删除字典数据
     */
    int deleteDictDataByIds(Long[] dictCodes);
}
