package com.ecomind.ai.domain.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;

/**
 * 报告任务响应 VO
 */
@Data
public class ReportTaskRespVO {

    /** 任务ID */
    private Long taskId;

    /** 任务名称 */
    private String taskName;

    /** 任务类型 */
    private String taskType;

    /** 任务类型文本 */
    private String taskTypeText;

    /** 报告年度 */
    private Integer reportYear;

    /** 组织ID */
    private Long orgId;

    /** 组织名称 */
    private String orgName;

    /** 数据范围 */
    private String dataScope;

    /** 模板ID */
    private Long templateId;

    /** 模板名称 */
    private String templateName;

    /** 适用标准 */
    private String standardType;

    /** 任务状态 */
    private String taskStatus;

    /** 任务状态文本 */
    private String taskStatusText;

    /** 进度百分比 */
    private Integer progress;

    /** 报告文件ID */
    private Long reportFileId;

    /** 报告文件URL */
    private String reportFileUrl;

    /** 报告摘要 */
    private String reportSummary;

    /** 使用的AI模型 */
    private String aiModel;

    /** 报告格式 */
    private String reportFormat;

    /** 错误信息 */
    private String errorMsg;

    /** 开始时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date startTime;

    /** 结束时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date endTime;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;
}
