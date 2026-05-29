package com.ecomind.carbon.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ecomind.common.core.domain.BaseEntity;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 碳核算结果汇总表 carbon_calculation_result
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("carbon_calculation_result")
public class CarbonCalculationResult extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /** 结果ID */
    @TableId(type = IdType.AUTO)
    private Long resultId;

    /** 企业ID */
    private Long enterpriseId;

    /** Scope类型（Scope1/Scope2/Scope3） */
    private String scopeType;

    /** 排放类别 */
    private String category;

    /** 子类别 */
    private String subCategory;

    /** 核算周期（daily/monthly/quarterly/yearly） */
    private String periodType;

    /** 周期开始 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date periodStart;

    /** 周期结束 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date periodEnd;

    /** 活动数据 */
    private BigDecimal activityData;

    /** 活动数据单位 */
    private String activityUnit;

    /** 使用排放因子 */
    private BigDecimal emissionFactor;

    /** 排放因子单位 */
    private String factorUnit;

    /** CO2排放量(tCO2e) */
    private BigDecimal co2Emission;

    /** CH4排放量(tCO2e) */
    private BigDecimal ch4Emission;

    /** N2O排放量(tCO2e) */
    private BigDecimal n2oEmission;

    /** 总CO2当量(tCO2e) */
    private BigDecimal totalCo2e;

    /** 不确定性(%) */
    private BigDecimal uncertainty;

    /** 核算方法学（GHG_Protocol/ISO14064） */
    private String calculationMethod;

    /** 状态（pending/calculated/verified） */
    private String calculationStatus;
}
