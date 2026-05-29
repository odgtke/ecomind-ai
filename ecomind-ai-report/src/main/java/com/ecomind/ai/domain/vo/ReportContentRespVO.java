package com.ecomind.ai.domain.vo;

import lombok.Data;

import java.util.List;

/**
 * 报告内容响应 VO
 */
@Data
public class ReportContentRespVO {

    /** 任务ID */
    private Long taskId;

    /** 报告章节列表 */
    private List<ChapterVO> chapters;

    @Data
    public static class ChapterVO {
        /** 章节编号 */
        private Integer chapterNo;

        /** 章节标题 */
        private String chapterTitle;

        /** 章节内容 */
        private String chapterContent;

        /** 图表数据(JSON字符串) */
        private String chartsData;
    }
}
