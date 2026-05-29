package com.ecomind.carbon.domain.vo;

import lombok.Data;

import java.math.BigDecimal;

/**
 * 仪表盘汇总数据 VO
 */
@Data
public class CarbonDashboardSummary {

    /** Scope1 总排放量(tCO2e) */
    private BigDecimal scope1Total;

    /** Scope2 总排放量(tCO2e) */
    private BigDecimal scope2Total;

    /** Scope3 总排放量(tCO2e) */
    private BigDecimal scope3Total;

    /** 总排放量(tCO2e) */
    private BigDecimal totalEmission;

    /** 碳排放强度(tCO2e/万元产值) */
    private BigDecimal emissionIntensity;

    /** 同比变化百分比(%) */
    private BigDecimal yoyChange;

    /** 环比变化百分比(%) */
    private BigDecimal momChange;

    /** 减排目标完成率(%) */
    private BigDecimal reductionTargetRate;

    /** 数据质量评分(0-100) */
    private BigDecimal dataQualityScore;

    /** 异常数据数量 */
    private Integer anomalyCount;
}
