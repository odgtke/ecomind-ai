package com.ecomind.ai.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ecomind.common.core.domain.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 报告模板表 report_template
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("report_template")
public class ReportTemplate extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /** 模板ID */
    @TableId(type = IdType.AUTO)
    private Long templateId;

    /** 模板编码 */
    private String templateCode;

    /** 模板名称 */
    private String templateName;

    /** 适用标准(GRI/TCFD/ISSB/CSRD/SEC/CBAM/ESG_CN) */
    private String standardType;

    /** 语言(zh-CN/en-US/ja-JP/fr-FR) */
    private String language;

    /** 模板内容结构(JSON) */
    private String templateContent;

    /** 版本号 */
    private String version;

    /** 模板描述 */
    private String description;

    /** 状态（0正常 1停用） */
    private String status;

    /** 删除标志（0代表存在 2代表删除） */
    private String delFlag;
}
