package com.ecomind.ai.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ecomind.ai.domain.AiReportContent;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * AI报告内容Mapper
 */
public interface AiReportContentMapper extends BaseMapper<AiReportContent> {

    /**
     * 根据任务ID查询报告内容列表
     */
    List<AiReportContent> selectContentByTaskId(Long taskId);

    /**
     * 批量插入报告内容
     */
    int batchInsertContent(@Param("contents") List<AiReportContent> contents);

    /**
     * 新增报告内容
     */
    int insertContent(AiReportContent content);

    /**
     * 修改报告内容
     */
    int updateContent(AiReportContent content);

    /**
     * 删除任务相关的报告内容
     */
    int deleteContentByTaskId(Long taskId);
}
