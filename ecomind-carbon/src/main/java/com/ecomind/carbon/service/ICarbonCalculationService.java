package com.ecomind.carbon.service;

import com.ecomind.carbon.domain.vo.CarbonCalculationRequest;
import com.ecomind.carbon.domain.vo.CarbonCalculationResponse;

/**
 * 碳核算核心 业务层
 */
public interface ICarbonCalculationService {

    /**
     * 执行碳核算
     *
     * @param request 核算请求
     * @param createBy 创建者
     * @return 核算响应
     */
    CarbonCalculationResponse calculate(CarbonCalculationRequest request, String createBy);

    /**
     * 核算 Scope 1 排放
     */
    void calculateScope1(CarbonCalculationRequest request, CarbonCalculationResponse response, String createBy);

    /**
     * 核算 Scope 2 排放
     */
    void calculateScope2(CarbonCalculationRequest request, CarbonCalculationResponse response, String createBy);

    /**
     * 数据质量评分
     */
    CarbonCalculationResponse.DataQualityScore evaluateDataQuality(Long enterpriseId, java.util.Date startTime, java.util.Date endTime);

    /**
     * 异常数据检测
     */
    java.util.List<CarbonCalculationResponse.AnomalyData> detectAnomalies(Long enterpriseId, java.util.Date startTime, java.util.Date endTime);
}
