package com.ecomind.ai.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ecomind.common.core.domain.BaseEntity;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 * AI报告生成任务表 ai_report_task
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("ai_report_task")
public class AiReportTask extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /** 任务ID */
    @TableId(type = IdType.AUTO)
    private Long taskId;

    /** 任务名称 */
    private String taskName;

    /** 任务类型（1碳排放报告 2ESG报告 3减排方案 4供应链分析 5其他） */
    private String taskType;

    /** 报告年度 */
    private Integer reportYear;

    /** 组织ID */
    private Long orgId;

    /** 数据范围 */
    private String dataScope;

    /** 任务状态（0待执行 1执行中 2已完成 3执行失败） */
    private String taskStatus;

    /** 进度百分比(0-100) */
    private Integer progress;

    /** 生成报告文件ID (关联 sys_file) */
    private Long reportFileId;

    /** 报告摘要 */
    private String reportSummary;

    /** 使用的AI模型 */
    private String aiModel;

    /** 提示词Token数 */
    private Integer promptTokens;

    /** 生成Token数 */
    private Integer completionTokens;

    /** 错误信息 */
    private String errorMsg;

    /** 开始时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date startTime;

    /** 结束时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date endTime;

    /** 删除标志（0代表存在 2代表删除） */
    private String delFlag;
}
