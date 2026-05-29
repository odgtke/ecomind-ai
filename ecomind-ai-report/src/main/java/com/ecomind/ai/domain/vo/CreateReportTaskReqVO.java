package com.ecomind.ai.domain.vo;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * 创建报告任务请求 DTO
 */
@Data
public class CreateReportTaskReqVO {

    /** 任务名称 */
    @NotBlank(message = "任务名称不能为空")
    private String taskName;

    /** 任务类型（1碳排放报告 2ESG报告 3减排方案 4供应链分析 5其他） */
    @NotBlank(message = "任务类型不能为空")
    private String taskType;

    /** 报告年度 */
    @NotNull(message = "报告年度不能为空")
    private Integer reportYear;

    /** 组织ID */
    @NotNull(message = "组织ID不能为空")
    private Long orgId;

    /** 数据范围 */
    private String dataScope;

    /** 模板ID */
    @NotNull(message = "模板ID不能为空")
    private Long templateId;

    /** 报告格式(PDF/Word/HTML) */
    @NotBlank(message = "报告格式不能为空")
    private String reportFormat;

    /** 语言(zh-CN/en-US/ja-JP/fr-FR) */
    private String language;
}
