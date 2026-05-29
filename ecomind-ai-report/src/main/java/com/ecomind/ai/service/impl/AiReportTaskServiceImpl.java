package com.ecomind.ai.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ecomind.ai.domain.AiReportTask;
import com.ecomind.ai.domain.ReportTemplate;
import com.ecomind.ai.domain.vo.CreateReportTaskReqVO;
import com.ecomind.ai.domain.vo.ReportTaskRespVO;
import com.ecomind.ai.mapper.AiReportTaskMapper;
import com.ecomind.ai.service.IAiReportTaskService;
import com.ecomind.ai.service.IReportTemplateService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * AI报告任务 业务层处理
 */
@Service
public class AiReportTaskServiceImpl extends ServiceImpl<AiReportTaskMapper, AiReportTask> implements IAiReportTaskService {

    @Autowired
    private AiReportTaskMapper taskMapper;

    @Autowired
    private IReportTemplateService templateService;

    @Override
    public List<AiReportTask> selectReportTaskList(AiReportTask task) {
        return taskMapper.selectReportTaskList(task);
    }

    @Override
    public ReportTaskRespVO selectReportTaskById(Long taskId) {
        AiReportTask task = taskMapper.selectReportTaskById(taskId);
        if (task == null) {
            return null;
        }
        return convertToRespVO(task);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createReportTask(CreateReportTaskReqVO reqVO, String createBy) {
        // 验证模板是否存在
        ReportTemplate template = templateService.selectTemplateById(reqVO.getTemplateId());
        if (template == null) {
            throw new RuntimeException("报告模板不存在");
        }

        AiReportTask task = new AiReportTask();
        BeanUtils.copyProperties(reqVO, task);
        task.setTaskStatus("0"); // 待执行
        task.setProgress(0);
        task.setCreateBy(createBy);

        taskMapper.insertReportTask(task);
        return task.getTaskId();
    }

    @Override
    public boolean updateTaskProgress(Long taskId, Integer progress) {
        return taskMapper.updateTaskProgress(taskId, progress) > 0;
    }

    @Override
    public boolean updateTaskStatus(Long taskId, String taskStatus) {
        AiReportTask task = new AiReportTask();
        task.setTaskId(taskId);
        task.setTaskStatus(taskStatus);
        if ("1".equals(taskStatus)) {
            task.setStartTime(new Date());
        } else if ("2".equals(taskStatus) || "3".equals(taskStatus)) {
            task.setEndTime(new Date());
        }
        return taskMapper.updateReportTask(task) > 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteReportTaskByIds(Long[] taskIds) {
        return taskMapper.deleteReportTaskByIds(taskIds) > 0;
    }

    /**
     * 转换为响应VO
     */
    private ReportTaskRespVO convertToRespVO(AiReportTask task) {
        ReportTaskRespVO respVO = new ReportTaskRespVO();
        BeanUtils.copyProperties(task, respVO);

        // 任务类型文本
        Map<String, String> taskTypeMap = new HashMap<>();
        taskTypeMap.put("1", "碳排放报告");
        taskTypeMap.put("2", "ESG报告");
        taskTypeMap.put("3", "减排方案");
        taskTypeMap.put("4", "供应链分析");
        taskTypeMap.put("5", "其他");
        respVO.setTaskTypeText(taskTypeMap.getOrDefault(task.getTaskType(), "未知"));

        // 任务状态文本
        Map<String, String> statusMap = new HashMap<>();
        statusMap.put("0", "待执行");
        statusMap.put("1", "执行中");
        statusMap.put("2", "已完成");
        statusMap.put("3", "执行失败");
        respVO.setTaskStatusText(statusMap.getOrDefault(task.getTaskStatus(), "未知"));

        return respVO;
    }
}
