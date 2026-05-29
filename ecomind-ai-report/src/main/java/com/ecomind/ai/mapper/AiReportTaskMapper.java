package com.ecomind.ai.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ecomind.ai.domain.AiReportTask;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * AI报告任务Mapper
 */
public interface AiReportTaskMapper extends BaseMapper<AiReportTask> {

    /**
     * 查询报告任务列表
     */
    List<AiReportTask> selectReportTaskList(AiReportTask task);

    /**
     * 根据任务ID查询任务
     */
    AiReportTask selectReportTaskById(Long taskId);

    /**
     * 新增报告任务
     */
    int insertReportTask(AiReportTask task);

    /**
     * 修改报告任务
     */
    int updateReportTask(AiReportTask task);

    /**
     * 更新任务进度
     */
    int updateTaskProgress(@Param("taskId") Long taskId, @Param("progress") Integer progress);

    /**
     * 更新任务状态
     */
    int updateTaskStatus(@Param("taskId") Long taskId, @Param("taskStatus") String taskStatus);

    /**
     * 删除报告任务
     */
    int deleteReportTaskById(Long taskId);

    /**
     * 批量删除报告任务
     */
    int deleteReportTaskByIds(Long[] taskIds);
}
