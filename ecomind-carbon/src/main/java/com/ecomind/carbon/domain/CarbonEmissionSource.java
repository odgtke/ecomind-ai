package com.ecomind.carbon.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ecomind.common.core.domain.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

/**
 * 碳排放源表 carbon_emission_source
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("carbon_emission_source")
public class CarbonEmissionSource extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /** 排放源ID */
    @TableId(type = IdType.AUTO)
    private Long sourceId;

    /** 排放源编码 */
    private String sourceCode;

    /** 排放源名称 */
    private String sourceName;

    /** 排放源类型（1固定燃烧 2移动燃烧 3工艺排放 4逸散排放 5间接排放） */
    private String sourceType;

    /** 所属分类ID */
    private Long categoryId;

    /** 计量单位 */
    private String unit;

    /** 排放因子 */
    private BigDecimal emissionFactor;

    /** 排放因子来源 */
    private String factorSource;

    /** 状态（0正常 1停用） */
    private String status;

    /** 删除标志（0代表存在 2代表删除） */
    private String delFlag;
}
