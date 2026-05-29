package com.ecomind.ai.controller;

import com.ecomind.ai.domain.vo.ReportContentRespVO;
import com.ecomind.ai.service.IAiReportContentService;
import com.ecomind.common.core.domain.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * AI报告内容查询
 */
@RestController
@RequestMapping("/ai/report-content")
public class AiReportContentController {

    @Autowired
    private IAiReportContentService contentService;

    /**
     * 根据任务ID获取报告内容快照
     */
    @GetMapping("/{taskId}")
    public R<ReportContentRespVO> getContent(@PathVariable Long taskId) {
        return R.ok(contentService.selectContentByTaskId(taskId));
    }
}
