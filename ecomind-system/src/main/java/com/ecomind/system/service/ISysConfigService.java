package com.ecomind.system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ecomind.system.domain.SysConfig;

import java.util.List;

/**
 * 参数配置 业务层
 */
public interface ISysConfigService extends IService<SysConfig> {

    /**
     * 查询参数配置信息
     */
    SysConfig selectConfigById(Long configId);

    /**
     * 根据键名查询参数配置信息
     */
    String selectConfigByKey(String configKey);

    /**
     * 查询参数配置列表
     */
    List<SysConfig> selectConfigList(SysConfig config);

    /**
     * 校验参数键名是否唯一
     */
    boolean checkConfigKeyUnique(SysConfig config);

    /**
     * 新增参数配置
     */
    boolean insertConfig(SysConfig config);

    /**
     * 修改参数配置
     */
    boolean updateConfig(SysConfig config);

    /**
     * 删除参数配置
     */
    boolean deleteConfigByIds(Long[] configIds);
}
