package com.ecomind.ai.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ecomind.ai.domain.ReportReview;
import com.ecomind.ai.domain.vo.ReportReviewReqVO;

import java.util.List;

/**
 * 报告审核 业务层
 */
public interface IReportReviewService extends IService<ReportReview> {

    /**
     * 根据任务ID查询审核记录列表
     */
    List<ReportReview> selectReviewByTaskId(Long taskId);

    /**
     * 根据任务ID查询最新审核记录
     */
    ReportReview selectLatestReviewByTaskId(Long taskId);

    /**
     * 提交报告审核
     */
    boolean submitReview(ReportReviewReqVO reqVO, String createBy);
}
