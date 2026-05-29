package com.ecomind.carbon.domain.vo;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * 碳核算响应 VO
 */
@Data
public class CarbonCalculationResponse {

    /** Scope1 总排放量(tCO2e) */
    private BigDecimal scope1Total;

    /** Scope2 总排放量(tCO2e) */
    private BigDecimal scope2Total;

    /** 总CO2当量(tCO2e) */
    private BigDecimal totalCo2e;

    /** 核算明细列表 */
    private List<CalculationDetailItem> calculationDetails;

    /** 数据质量评分 */
    private DataQualityScore dataQualityScore;

    /** 异常数据列表 */
    private List<AnomalyData> anomalies;

    @Data
    public static class CalculationDetailItem {
        /** 排放类别 */
        private String category;
        /** 子类别 */
        private String subCategory;
        /** 活动数据 */
        private BigDecimal activityData;
        /** 活动数据单位 */
        private String activityUnit;
        /** 排放因子 */
        private BigDecimal emissionFactor;
        /** 排放量(tCO2e) */
        private BigDecimal emissionValue;
    }

    @Data
    public static class DataQualityScore {
        /** 完整性评分(0-100) */
        private BigDecimal completeness;
        /** 准确性评分(0-100) */
        private BigDecimal accuracy;
        /** 时效性评分(0-100) */
        private BigDecimal timeliness;
        /** 综合评分 */
        private BigDecimal overallScore;
    }

    @Data
    public static class AnomalyData {
        /** 能耗数据ID */
        private Long energyDataId;
        /** 异常类型 */
        private String anomalyType;
        /** 异常描述 */
        private String description;
        /** 原始值 */
        private BigDecimal originalValue;
        /** 预期范围 */
        private String expectedRange;
    }
}
