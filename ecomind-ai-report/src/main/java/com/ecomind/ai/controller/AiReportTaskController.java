package com.ecomind.ai.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ecomind.ai.domain.AiReportTask;
import com.ecomind.ai.domain.vo.CreateReportTaskReqVO;
import com.ecomind.ai.domain.vo.ReportTaskRespVO;
import com.ecomind.ai.service.IAiReportTaskService;
import com.ecomind.common.core.domain.R;
import javax.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * AI报告任务管理
 */
@RestController
@RequestMapping("/ai/report-tasks")
public class AiReportTaskController {

    @Autowired
    private IAiReportTaskService taskService;

    /**
     * 获取报告任务列表
     */
    @GetMapping
    public R<Page<AiReportTask>> list(AiReportTask task,
                                       @RequestParam(defaultValue = "1") Integer pageNum,
                                       @RequestParam(defaultValue = "10") Integer pageSize) {
        List<AiReportTask> list = taskService.selectReportTaskList(task);
        Page<AiReportTask> page = new Page<>(pageNum, pageSize);
        page.setRecords(list);
        page.setTotal(list.size());
        return R.ok(page);
    }

    /**
     * 根据任务ID获取详细信息（含状态、进度）
     */
    @GetMapping("/{taskId}")
    public R<ReportTaskRespVO> getInfo(@PathVariable Long taskId) {
        return R.ok(taskService.selectReportTaskById(taskId));
    }

    /**
     * 创建报告生成任务
     */
    @PostMapping
    public R<Long> create(@Valid @RequestBody CreateReportTaskReqVO reqVO) {
        Long taskId = taskService.createReportTask(reqVO, "admin");
        return R.ok("任务创建成功", taskId);
    }

    /**
     * 删除报告任务
     */
    @DeleteMapping("/{taskIds}")
    public R<Void> remove(@PathVariable Long[] taskIds) {
        return taskService.deleteReportTaskByIds(taskIds) ? R.ok("删除成功") : R.fail("删除失败");
    }
}
