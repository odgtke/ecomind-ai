package com.ecomind.ai.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ecomind.ai.domain.ReportReview;
import com.ecomind.ai.mapper.ReportReviewMapper;
import com.ecomind.ai.service.IReportReviewService;
import com.ecomind.ai.domain.vo.ReportReviewReqVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

/**
 * 报告审核 业务层处理
 */
@Service
public class ReportReviewServiceImpl extends ServiceImpl<ReportReviewMapper, ReportReview> implements IReportReviewService {

    @Autowired
    private ReportReviewMapper reviewMapper;

    @Override
    public List<ReportReview> selectReviewByTaskId(Long taskId) {
        return reviewMapper.selectReviewByTaskId(taskId);
    }

    @Override
    public ReportReview selectLatestReviewByTaskId(Long taskId) {
        return reviewMapper.selectLatestReviewByTaskId(taskId);
    }

    @Override
    public boolean submitReview(ReportReviewReqVO reqVO, String createBy) {
        ReportReview review = new ReportReview();
        review.setTaskId(reqVO.getTaskId());
        review.setReviewStatus(reqVO.getReviewStatus());
        review.setReviewer(createBy);
        review.setReviewComment(reqVO.getReviewComment());
        review.setReviewTime(new Date());
        review.setCreateBy(createBy);

        return reviewMapper.insertReview(review) > 0;
    }
}
