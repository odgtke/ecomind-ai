package com.ecomind.ai.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ecomind.ai.domain.AiReportContent;
import com.ecomind.ai.domain.vo.ReportContentRespVO;

import java.util.List;

/**
 * AI报告内容 业务层
 */
public interface IAiReportContentService extends IService<AiReportContent> {

    /**
     * 根据任务ID查询报告内容
     */
    ReportContentRespVO selectContentByTaskId(Long taskId);

    /**
     * 批量保存报告内容
     */
    boolean batchSaveContent(Long taskId, List<AiReportContent> contents, String createBy);

    /**
     * 删除任务相关的报告内容
     */
    boolean deleteContentByTaskId(Long taskId);
}
