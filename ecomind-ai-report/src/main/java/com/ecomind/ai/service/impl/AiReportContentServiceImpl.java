package com.ecomind.ai.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ecomind.ai.domain.AiReportContent;
import com.ecomind.ai.mapper.AiReportContentMapper;
import com.ecomind.ai.domain.vo.ReportContentRespVO;
import com.ecomind.ai.service.IAiReportContentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

/**
 * AI报告内容 业务层处理
 */
@Service
public class AiReportContentServiceImpl extends ServiceImpl<AiReportContentMapper, AiReportContent> implements IAiReportContentService {

    @Autowired
    private AiReportContentMapper contentMapper;

    @Override
    public ReportContentRespVO selectContentByTaskId(Long taskId) {
        List<AiReportContent> contents = contentMapper.selectContentByTaskId(taskId);
        ReportContentRespVO respVO = new ReportContentRespVO();
        respVO.setTaskId(taskId);

        List<ReportContentRespVO.ChapterVO> chapters = new ArrayList<>();
        for (AiReportContent content : contents) {
            ReportContentRespVO.ChapterVO chapter = new ReportContentRespVO.ChapterVO();
            chapter.setChapterNo(content.getChapterNo());
            chapter.setChapterTitle(content.getChapterTitle());
            chapter.setChapterContent(content.getChapterContent());
            chapter.setChartsData(content.getChartsData());
            chapters.add(chapter);
        }
        respVO.setChapters(chapters);
        return respVO;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean batchSaveContent(Long taskId, List<AiReportContent> contents, String createBy) {
        // 先删除旧数据
        contentMapper.deleteContentByTaskId(taskId);
        // 再插入新数据
        for (AiReportContent content : contents) {
            content.setTaskId(taskId);
            content.setCreateBy(createBy);
        }
        return contentMapper.batchInsertContent(contents) > 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteContentByTaskId(Long taskId) {
        return contentMapper.deleteContentByTaskId(taskId) > 0;
    }
}
