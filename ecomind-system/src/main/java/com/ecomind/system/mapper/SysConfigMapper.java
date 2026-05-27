package com.ecomind.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ecomind.system.domain.SysConfig;

import java.util.List;

/**
 * 参数配置Mapper
 */
public interface SysConfigMapper extends BaseMapper<SysConfig> {

    /**
     * 查询参数配置信息
     */
    SysConfig selectConfigById(Long configId);

    /**
     * 根据键名查询参数配置信息
     */
    SysConfig selectConfigByKey(String configKey);

    /**
     * 查询参数配置列表
     */
    List<SysConfig> selectConfigList(SysConfig config);

    /**
     * 校验参数键名是否唯一
     */
    SysConfig checkConfigKeyUnique(String configKey);

    /**
     * 新增参数配置
     */
    int insertConfig(SysConfig config);

    /**
     * 修改参数配置
     */
    int updateConfig(SysConfig config);

    /**
     * 删除参数配置
     */
    int deleteConfigById(Long configId);

    /**
     * 批量删除参数配置
     */
    int deleteConfigByIds(Long[] configIds);
}
