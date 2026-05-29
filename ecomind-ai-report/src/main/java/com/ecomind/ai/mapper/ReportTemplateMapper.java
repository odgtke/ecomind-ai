package com.ecomind.ai.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ecomind.ai.domain.ReportTemplate;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 报告模板Mapper
 */
public interface ReportTemplateMapper extends BaseMapper<ReportTemplate> {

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
     * 新增模板
     */
    int insertTemplate(ReportTemplate template);

    /**
     * 修改模板
     */
    int updateTemplate(ReportTemplate template);

    /**
     * 删除模板
     */
    int deleteTemplateById(Long templateId);

    /**
     * 批量删除模板
     */
    int deleteTemplateByIds(Long[] templateIds);
}
