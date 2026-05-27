package com.ecomind.system.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ecomind.system.domain.SysConfig;
import com.ecomind.system.mapper.SysConfigMapper;
import com.ecomind.system.service.ISysConfigService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 参数配置 业务层处理
 */
@Service
public class SysConfigServiceImpl extends ServiceImpl<SysConfigMapper, SysConfig> implements ISysConfigService {

    @Autowired
    private SysConfigMapper configMapper;

    @Override
    public SysConfig selectConfigById(Long configId) {
        return configMapper.selectConfigById(configId);
    }

    @Override
    public String selectConfigByKey(String configKey) {
        SysConfig config = configMapper.selectConfigByKey(configKey);
        return config != null ? config.getConfigValue() : null;
    }

    @Override
    public List<SysConfig> selectConfigList(SysConfig config) {
        return configMapper.selectConfigList(config);
    }

    @Override
    public boolean checkConfigKeyUnique(SysConfig config) {
        Long configId = config.getConfigId() == null ? -1L : config.getConfigId();
        SysConfig info = configMapper.checkConfigKeyUnique(config.getConfigKey());
        return info == null || info.getConfigId().equals(configId);
    }

    @Override
    public boolean insertConfig(SysConfig config) {
        return configMapper.insertConfig(config) > 0;
    }

    @Override
    public boolean updateConfig(SysConfig config) {
        return configMapper.updateConfig(config) > 0;
    }

    @Override
    public boolean deleteConfigByIds(Long[] configIds) {
        for (Long configId : configIds) {
            configMapper.deleteConfigById(configId);
        }
        return true;
    }
}
