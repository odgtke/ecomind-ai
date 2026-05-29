package com.ecomind.carbon.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ecomind.carbon.domain.CarbonEmissionSource;
import com.ecomind.carbon.mapper.CarbonEmissionSourceMapper;
import com.ecomind.carbon.service.ICarbonEmissionSourceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 排放源 业务层处理
 */
@Service
public class CarbonEmissionSourceServiceImpl extends ServiceImpl<CarbonEmissionSourceMapper, CarbonEmissionSource> implements ICarbonEmissionSourceService {

    @Autowired
    private CarbonEmissionSourceMapper sourceMapper;

    @Override
    public List<CarbonEmissionSource> selectSourceList(CarbonEmissionSource source) {
        return sourceMapper.selectSourceList(source);
    }

    @Override
    public List<CarbonEmissionSource> selectBySourceType(String sourceType) {
        return sourceMapper.selectBySourceType(sourceType);
    }

    @Override
    public boolean checkCodeUnique(CarbonEmissionSource source) {
        Long sourceId = source.getSourceId() == null ? -1L : source.getSourceId();
        CarbonEmissionSource info = sourceMapper.checkCodeUnique(source.getSourceCode());
        return info == null || info.getSourceId().equals(sourceId);
    }

    @Override
    public boolean insertSource(CarbonEmissionSource source) {
        return sourceMapper.insertSource(source) > 0;
    }

    @Override
    public boolean updateSource(CarbonEmissionSource source) {
        return sourceMapper.updateSource(source) > 0;
    }

    @Override
    public boolean deleteSourceByIds(Long[] sourceIds) {
        return sourceMapper.deleteSourceByIds(sourceIds) > 0;
    }
}
