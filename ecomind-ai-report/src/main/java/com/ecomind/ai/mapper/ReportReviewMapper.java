package com.ecomind.ai.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ecomind.ai.domain.ReportReview;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 报告审核Mapper
 */
public interface ReportReviewMapper extends BaseMapper<ReportReview> {

    /**
     * 根据任务ID查询审核记录列表
     */
    List<ReportReview> selectReviewByTaskId(Long taskId);

    /**
     * 根据任务ID查询最新审核记录
     */
    ReportReview selectLatestReviewByTaskId(Long taskId);

    /**
     * 新增审核记录
     */
    int insertReview(ReportReview review);

    /**
     * 修改审核记录
     */
    int updateReview(ReportReview review);
}
