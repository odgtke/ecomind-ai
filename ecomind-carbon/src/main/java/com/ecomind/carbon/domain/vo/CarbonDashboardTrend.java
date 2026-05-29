package com.ecomind.carbon.domain.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 排放趋势数据 VO
 */
@Data
public class CarbonDashboardTrend {

    /** 时间点 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date periodDate;

    /** 周期标签（如 2024-01） */
    private String periodLabel;

    /** Scope1 排放量(tCO2e) */
    private BigDecimal scope1Emission;

    /** Scope2 排放量(tCO2e) */
    private BigDecimal scope2Emission;

    /** Scope3 排放量(tCO2e) */
    private BigDecimal scope3Emission;

    /** 总排放量(tCO2e) */
    private BigDecimal totalEmission;
}
