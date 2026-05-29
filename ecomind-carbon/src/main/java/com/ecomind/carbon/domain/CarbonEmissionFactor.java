package com.ecomind.carbon.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ecomind.common.core.domain.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

/**
 * 排放因子库表 carbon_emission_factor
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("carbon_emission_factor")
public class CarbonEmissionFactor extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /** 因子ID */
    @TableId(type = IdType.AUTO)
    private Long factorId;

    /** 因子编码 */
    private String factorCode;

    /** 因子名称 */
    private String factorName;

    /** 分类（电力/燃料/物料/运输等） */
    private String category;

    /** 子分类 */
    private String subCategory;

    /** 范围类型（Scope1/Scope2/Scope3） */
    private String scopeType;

    /** 单位（kgCO2e/kWh等） */
    private String unit;

    /** 排放因子值 */
    private BigDecimal factorValue;

    /** 数据来源（IPCC/EPA/生态环境部） */
    private String source;

    /** 适用地区 */
    private String region;

    /** 因子年份 */
    private Integer year;

    /** 不确定性(%) */
    private BigDecimal uncertainty;

    /** 状态（0正常 1停用） */
    private String status;

    /** 删除标志（0代表存在 2代表删除） */
    private String delFlag;
}
