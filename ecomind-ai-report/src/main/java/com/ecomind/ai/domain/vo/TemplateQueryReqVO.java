package com.ecomind.ai.domain.vo;

import lombok.Data;

/**
 * 模板查询请求 DTO
 */
@Data
public class TemplateQueryReqVO {

    /** 适用标准(GRI/TCFD/ISSB/CSRD/SEC/CBAM/ESG_CN) */
    private String standardType;

    /** 语言 */
    private String language;

    /** 状态（0正常 1停用） */
    private String status;

    /** 模板名称（模糊搜索） */
    private String templateName;

    /** 页码 */
    private Integer pageNum = 1;

    /** 每页大小 */
    private Integer pageSize = 10;
}
