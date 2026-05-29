package com.ecomind.carbon.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ecomind.carbon.domain.CarbonCalculationResult;
import com.ecomind.carbon.mapper.CarbonCalculationResultMapper;
import com.ecomind.carbon.service.ICarbonCalculationResultService;
import com.ecomind.carbon.domain.vo.CarbonDashboardSummary;
import com.ecomind.carbon.domain.vo.CarbonDashboardTrend;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 碳核算结果 业务层处理
 */
@Service
public class CarbonCalculationResultServiceImpl extends ServiceImpl<CarbonCalculationResultMapper, CarbonCalculationResult> implements ICarbonCalculationResultService {

    @Autowired
    private CarbonCalculationResultMapper resultMapper;

    @Override
    public List<CarbonCalculationResult> selectResultList(CarbonCalculationResult result) {
        return resultMapper.selectResultList(result);
    }

    @Override
    public CarbonCalculationResult selectResultWithDetails(Long resultId) {
        return resultMapper.selectById(resultId);
    }

    @Override
    public CarbonDashboardSummary selectDashboardSummary(Long enterpriseId, String periodType) {
        return resultMapper.selectDashboardSummary(enterpriseId, periodType);
    }

    @Override
    public List<CarbonDashboardTrend> selectTrendData(Long enterpriseId, String periodType, Integer limit) {
        return resultMapper.selectTrendData(enterpriseId, periodType, limit);
    }

    @Override
    public List<CarbonCalculationResult> selectScopeStructure(Long enterpriseId, String periodType) {
        return resultMapper.selectScopeStructure(enterpriseId, periodType);
    }

    @Override
    public boolean deleteResultByIds(Long[] resultIds) {
        return resultMapper.deleteResultByIds(resultIds) > 0;
    }
}
