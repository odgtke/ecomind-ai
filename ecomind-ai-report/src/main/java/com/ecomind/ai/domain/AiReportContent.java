package com.ecomind.ai.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ecomind.common.core.domain.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * AI报告内容快照表 ai_report_content
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("ai_report_content")
public class AiReportContent extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /** 内容ID */
    @TableId(type = IdType.AUTO)
    private Long contentId;

    /** 关联任务ID (FK -> ai_report_task) */
    private Long taskId;

    /** 章节编号 */
    private Integer chapterNo;

    /** 章节标题 */
    private String chapterTitle;

    /** 章节内容 */
    private String chapterContent;

    /** 图表数据(JSON) */
    private String chartsData;

    /** 删除标志（0代表存在 2代表删除） */
    private String delFlag;
}
