package com.ecomind.ai.controller;

import com.ecomind.ai.domain.ReportDataFill;
import com.ecomind.ai.service.IReportDataFillService;
import com.ecomind.common.core.domain.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 报告数据填充管理
 */
@RestController
@RequestMapping("/ai/report-data-fill")
public class ReportDataFillController {

    @Autowired
    private IReportDataFillService fillService;

    /**
     * 根据任务ID获取数据填充列表
     */
    @GetMapping("/{taskId}")
    public R<List<ReportDataFill>> getFillList(@PathVariable Long taskId) {
        return R.ok(fillService.selectFillByTaskId(taskId));
    }
}
