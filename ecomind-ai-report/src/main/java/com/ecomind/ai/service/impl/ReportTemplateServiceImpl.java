package com.ecomind.ai.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ecomind.ai.domain.ReportTemplate;
import com.ecomind.ai.mapper.ReportTemplateMapper;
import com.ecomind.ai.service.IReportTemplateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 报告模板 业务层处理
 */
@Service
public class ReportTemplateServiceImpl extends ServiceImpl<ReportTemplateMapper, ReportTemplate> implements IReportTemplateService {

    @Autowired
    private ReportTemplateMapper templateMapper;

    @Override
    public List<ReportTemplate> selectTemplateList(ReportTemplate template) {
        return templateMapper.selectTemplateList(template);
    }

    @Override
    public ReportTemplate selectTemplateById(Long templateId) {
        return templateMapper.selectTemplateById(templateId);
    }

    @Override
    public ReportTemplate selectTemplateByCode(String templateCode) {
        return templateMapper.selectTemplateByCode(templateCode);
    }

    @Override
    public boolean checkCodeUnique(ReportTemplate template) {
        Long templateId = template.getTemplateId() == null ? -1L : template.getTemplateId();
        ReportTemplate info = templateMapper.selectTemplateByCode(template.getTemplateCode());
        return info == null || info.getTemplateId().equals(templateId);
    }

    @Override
    public boolean insertTemplate(ReportTemplate template) {
        return templateMapper.insertTemplate(template) > 0;
    }

    @Override
    public boolean updateTemplate(ReportTemplate template) {
        return templateMapper.updateTemplate(template) > 0;
    }

    @Override
    public boolean deleteTemplateByIds(Long[] templateIds) {
        return templateMapper.deleteTemplateByIds(templateIds) > 0;
    }
}
