package com.ecomind.ai.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ecomind.ai.domain.ReportTemplate;
import com.ecomind.ai.service.IReportTemplateService;
import com.ecomind.common.core.domain.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 报告模板管理
 */
@RestController
@RequestMapping("/ai/report-templates")
public class ReportTemplateController {

    @Autowired
    private IReportTemplateService templateService;

    /**
     * 获取报告模板列表
     */
    @GetMapping
    public R<Page<ReportTemplate>> list(ReportTemplate template,
                                         @RequestParam(defaultValue = "1") Integer pageNum,
                                         @RequestParam(defaultValue = "10") Integer pageSize) {
        List<ReportTemplate> list = templateService.selectTemplateList(template);
        Page<ReportTemplate> page = new Page<>(pageNum, pageSize);
        page.setRecords(list);
        page.setTotal(list.size());
        return R.ok(page);
    }

    /**
     * 根据模板ID获取详细信息
     */
    @GetMapping("/{templateId}")
    public R<ReportTemplate> getInfo(@PathVariable Long templateId) {
        return R.ok(templateService.selectTemplateById(templateId));
    }

    /**
     * 新增报告模板
     */
    @PostMapping
    public R<Void> add(@RequestBody ReportTemplate template) {
        if (!templateService.checkCodeUnique(template)) {
            return R.fail("新增报告模板'" + template.getTemplateName() + "'失败，模板编码已存在");
        }
        return templateService.insertTemplate(template) ? R.ok("新增成功") : R.fail("新增失败");
    }

    /**
     * 修改报告模板
     */
    @PutMapping("/{templateId}")
    public R<Void> edit(@PathVariable Long templateId, @RequestBody ReportTemplate template) {
        template.setTemplateId(templateId);
        if (!templateService.checkCodeUnique(template)) {
            return R.fail("修改报告模板'" + template.getTemplateName() + "'失败，模板编码已存在");
        }
        return templateService.updateTemplate(template) ? R.ok("修改成功") : R.fail("修改失败");
    }

    /**
     * 删除报告模板
     */
    @DeleteMapping("/{templateIds}")
    public R<Void> remove(@PathVariable Long[] templateIds) {
        return templateService.deleteTemplateByIds(templateIds) ? R.ok("删除成功") : R.fail("删除失败");
    }
}
