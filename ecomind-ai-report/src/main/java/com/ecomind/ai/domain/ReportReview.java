package com.ecomind.ai.domain;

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
 * 报告审核记录表 report_review
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("report_review")
public class ReportReview extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /** 审核ID */
    @TableId(type = IdType.AUTO)
    private Long reviewId;

    /** 关联任务ID (FK -> ai_report_task) */
    private Long taskId;

    /** 审核状态（0待审核 1审核中 2通过 3驳回） */
    private String reviewStatus;

    /** 审核人 */
    private String reviewer;

    /** 审核意见 */
    private String reviewComment;

    /** 合规评分(0-100) */
    private BigDecimal complianceScore;

    /** 缺失项列表(JSON) */
    private String missingItems;

    /** 风险提示列表(JSON) */
    private String riskItems;

    /** 审核时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date reviewTime;

    /** 删除标志（0代表存在 2代表删除） */
    private String delFlag;
}
