package com.ecomind.ai.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ecomind.ai.domain.ReportDataFill;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 报告数据填充Mapper
 */
public interface ReportDataFillMapper extends BaseMapper<ReportDataFill> {

    /**
     * 根据任务ID查询数据填充列表
     */
    List<ReportDataFill> selectFillByTaskId(Long taskId);

    /**
     * 根据任务ID和字段编码查询
     */
    ReportDataFill selectFillByTaskIdAndFieldCode(@Param("taskId") Long taskId, @Param("fieldCode") String fieldCode);

    /**
     * 批量插入数据填充
     */
    int batchInsertFill(@Param("fills") List<ReportDataFill> fills);

    /**
     * 新增数据填充
     */
    int insertFill(ReportDataFill fill);

    /**
     * 修改数据填充
     */
    int updateFill(ReportDataFill fill);

    /**
     * 删除任务相关的数据填充
     */
    int deleteFillByTaskId(Long taskId);
}
