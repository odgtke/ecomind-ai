package com.ecomind.carbon.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ecomind.carbon.domain.CarbonCalculationResult;
import com.ecomind.carbon.domain.vo.CarbonDashboardSummary;
import com.ecomind.carbon.domain.vo.CarbonDashboardTrend;

import java.util.Date;
import java.util.List;

/**
 * 碳核算结果 业务层
 */
public interface ICarbonCalculationResultService extends IService<CarbonCalculationResult> {

    /**
     * 查询核算结果列表
     */
    List<CarbonCalculationResult> selectResultList(CarbonCalculationResult result);

    /**
     * 根据核算结果ID查询详情（含明细）
     */
    CarbonCalculationResult selectResultWithDetails(Long resultId);

    /**
     * 查询仪表盘汇总数据
     */
    CarbonDashboardSummary selectDashboardSummary(Long enterpriseId, String periodType);

    /**
     * 查询排放趋势数据
     */
    List<CarbonDashboardTrend> selectTrendData(Long enterpriseId, String periodType, Integer limit);

    /**
     * 查询Scope排放结构
     */
    List<CarbonCalculationResult> selectScopeStructure(Long enterpriseId, String periodType);

    /**
     * 删除核算结果
     */
    boolean deleteResultByIds(Long[] resultIds);
}
