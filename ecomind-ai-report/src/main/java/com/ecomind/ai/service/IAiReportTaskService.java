package com.ecomind.ai.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ecomind.ai.domain.AiReportTask;
import com.ecomind.ai.domain.vo.ReportTaskRespVO;

import java.util.List;

/**
 * AI报告任务 业务层
 */
public interface IAiReportTaskService extends IService<AiReportTask> {

    /**
     * 查询报告任务列表
     */
    List<AiReportTask> selectReportTaskList(AiReportTask task);

    /**
     * 根据任务ID查询任务
     */
    ReportTaskRespVO selectReportTaskById(Long taskId);

    /**
     * 创建报告生成任务
     */
    Long createReportTask(com.ecomind.ai.domain.vo.CreateReportTaskReqVO reqVO, String createBy);

    /**
     * 更新任务进度
     */
    boolean updateTaskProgress(Long taskId, Integer progress);

    /**
     * 更新任务状态
     */
    boolean updateTaskStatus(Long taskId, String taskStatus);

    /**
     * 删除报告任务
     */
    boolean deleteReportTaskByIds(Long[] taskIds);
}
