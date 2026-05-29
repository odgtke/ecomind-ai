package com.ecomind.ai.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ecomind.common.core.domain.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

/**
 * 报告数据填充记录表 report_data_fill
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("report_data_fill")
public class ReportDataFill extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /** 填充ID */
    @TableId(type = IdType.AUTO)
    private Long fillId;

    /** 关联任务ID (FK -> ai_report_task) */
    private Long taskId;

    /** 字段编码 */
    private String fieldCode;

    /** 字段名称 */
    private String fieldName;

    /** 字段值 */
    private String fieldValue;

    /** 填充来源(system自动/ai_estimate/AI估算/manual人工录入) */
    private String fillSource;

    /** 置信度(%) */
    private BigDecimal confidence;

    /** 是否为估算值(0否 1是) */
    private String isEstimated;

    /** 删除标志（0代表存在 2代表删除） */
    private String delFlag;
}
