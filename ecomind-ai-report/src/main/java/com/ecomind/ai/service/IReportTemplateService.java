package com.ecomind.ai.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ecomind.ai.domain.ReportTemplate;

import java.util.List;

/**
 * 报告模板 业务层
 */
public interface IReportTemplateService extends IService<ReportTemplate> {

    /**
     * 查询模板列表
     */
    List<ReportTemplate> selectTemplateList(ReportTemplate template);

    /**
     * 根据模板ID查询模板
     */
    ReportTemplate selectTemplateById(Long templateId);

    /**
     * 根据模板编码查询模板
     */
    ReportTemplate selectTemplateByCode(String templateCode);

    /**
     * 校验模板编码是否唯一
     */
    boolean checkCodeUnique(ReportTemplate template);

    /**
     * 新增模板
     */
    boolean insertTemplate(ReportTemplate template);

    /**
     * 修改模板
     */
    boolean updateTemplate(ReportTemplate template);

    /**
     * 删除模板
     */
    boolean deleteTemplateByIds(Long[] templateIds);
}
