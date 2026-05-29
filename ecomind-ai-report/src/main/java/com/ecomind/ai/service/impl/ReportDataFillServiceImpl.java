package com.ecomind.ai.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ecomind.ai.domain.ReportDataFill;
import com.ecomind.ai.mapper.ReportDataFillMapper;
import com.ecomind.ai.service.IReportDataFillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 报告数据填充 业务层处理
 */
@Service
public class ReportDataFillServiceImpl extends ServiceImpl<ReportDataFillMapper, ReportDataFill> implements IReportDataFillService {

    @Autowired
    private ReportDataFillMapper fillMapper;

    @Override
    public List<ReportDataFill> selectFillByTaskId(Long taskId) {
        return fillMapper.selectFillByTaskId(taskId);
    }

    @Override
    public ReportDataFill selectFillByTaskIdAndFieldCode(Long taskId, String fieldCode) {
        return fillMapper.selectFillByTaskIdAndFieldCode(taskId, fieldCode);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean batchSaveFill(Long taskId, List<ReportDataFill> fills, String createBy) {
        for (ReportDataFill fill : fills) {
            fill.setTaskId(taskId);
            fill.setCreateBy(createBy);
        }
        return fillMapper.batchInsertFill(fills) > 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteFillByTaskId(Long taskId) {
        return fillMapper.deleteFillByTaskId(taskId) > 0;
    }
}
