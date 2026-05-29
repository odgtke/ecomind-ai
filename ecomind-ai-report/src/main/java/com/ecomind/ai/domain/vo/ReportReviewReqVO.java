package com.ecomind.ai.domain.vo;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * 报告审核请求 DTO
 */
@Data
public class ReportReviewReqVO {

    /** 任务ID */
    @NotNull(message = "任务ID不能为空")
    private Long taskId;

    /** 审核状态（0待审核 1审核中 2通过 3驳回） */
    @NotBlank(message = "审核状态不能为空")
    private String reviewStatus;

    /** 审核意见 */
    private String reviewComment;
}
