package com.ecomind.ai.controller;

import com.ecomind.ai.domain.ReportReview;
import com.ecomind.ai.domain.vo.ReportReviewReqVO;
import com.ecomind.ai.service.IReportReviewService;
import com.ecomind.common.core.domain.R;
import javax.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 报告审核管理
 */
@RestController
@RequestMapping("/ai/report-review")
public class ReportReviewController {

    @Autowired
    private IReportReviewService reviewService;

    /**
     * 根据任务ID获取审核记录列表
     */
    @GetMapping("/{taskId}")
    public R<List<ReportReview>> getReviewList(@PathVariable Long taskId) {
        return R.ok(reviewService.selectReviewByTaskId(taskId));
    }

    /**
     * 提交报告审核
     */
    @PostMapping
    public R<Void> submitReview(@Valid @RequestBody ReportReviewReqVO reqVO) {
        return reviewService.submitReview(reqVO, "admin") ? R.ok("审核提交成功") : R.fail("审核提交失败");
    }
}
