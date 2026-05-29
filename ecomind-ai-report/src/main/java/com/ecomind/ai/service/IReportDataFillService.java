package com.ecomind.ai.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ecomind.ai.domain.ReportDataFill;

import java.util.List;

/**
 * 报告数据填充 业务层
 */
public interface IReportDataFillService extends IService<ReportDataFill> {

    /**
     * 根据任务ID查询数据填充列表
     */
    List<ReportDataFill> selectFillByTaskId(Long taskId);

    /**
     * 根据任务ID和字段编码查询
     */
    ReportDataFill selectFillByTaskIdAndFieldCode(Long taskId, String fieldCode);

    /**
     * 批量保存数据填充
     */
    boolean batchSaveFill(Long taskId, List<ReportDataFill> fills, String createBy);

    /**
     * 删除任务相关的数据填充
     */
    boolean deleteFillByTaskId(Long taskId);
}
