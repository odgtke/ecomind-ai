package com.ecomind.carbon.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ecomind.common.core.domain.R;
import com.ecomind.carbon.domain.CarbonCalculationResult;
import com.ecomind.carbon.service.ICarbonCalculationResultService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 碳核算结果
 */
@RestController
@RequestMapping("/carbon/calculation-result")
public class CarbonCalculationResultController {

    private static final Logger log = LoggerFactory.getLogger(CarbonCalculationResultController.class);

    @Autowired
    private ICarbonCalculationResultService resultService;

    /**
     * 获取核算结果列表
     */
    @GetMapping("/list")
    public R<Page<CarbonCalculationResult>> list(CarbonCalculationResult result,
                                                   @RequestParam(defaultValue = "1") Integer pageNum,
                                                   @RequestParam(defaultValue = "10") Integer pageSize) {
        log.info("查询核算结果列表，pageNum={}, pageSize={}", pageNum, pageSize);
        List<CarbonCalculationResult> list = resultService.selectResultList(result);
        Page<CarbonCalculationResult> page = new Page<>(pageNum, pageSize);
        page.setRecords(list);
        page.setTotal(list.size());
        return R.ok(page);
    }

    /**
     * 根据结果编号获取详细信息
     */
    @GetMapping(value = {"/", "/{resultId}"})
    public R<CarbonCalculationResult> getInfo(@PathVariable(value = "resultId", required = false) Long resultId) {
        if (resultId != null) {
            log.info("查询核算结果详情，resultId={}", resultId);
            return R.ok(resultService.selectResultWithDetails(resultId));
        }
        return R.ok();
    }

    /**
     * 获取核算明细
     */
    @GetMapping("/{resultId}/details")
    public R<CarbonCalculationResult> getDetails(@PathVariable Long resultId) {
        log.info("查询核算明细，resultId={}", resultId);
        return R.ok(resultService.selectResultWithDetails(resultId));
    }

    /**
     * 新增核算结果
     */
    @PostMapping
    public R<Void> add(@Validated @RequestBody CarbonCalculationResult result) {
        log.info("新增碳核算结果，enterpriseId={}, scopeType={}", result.getEnterpriseId(), result.getScopeType());
        try {
            boolean success = resultService.save(result);
            return success ? R.ok("新增成功") : R.fail("新增失败");
        } catch (Exception e) {
            log.error("新增碳核算结果失败", e);
            return R.fail("新增碳核算结果失败：" + e.getMessage());
        }
    }

    /**
     * 修改核算结果
     */
    @PutMapping
    public R<Void> edit(@Validated @RequestBody CarbonCalculationResult result) {
        log.info("修改碳核算结果，resultId={}", result.getResultId());
        try {
            boolean success = resultService.updateById(result);
            return success ? R.ok("修改成功") : R.fail("修改失败");
        } catch (Exception e) {
            log.error("修改碳核算结果失败，resultId={}", result.getResultId(), e);
            return R.fail("修改碳核算结果失败：" + e.getMessage());
        }
    }

    /**
     * 删除核算结果
     */
    @DeleteMapping("/{resultIds}")
    public R<Void> remove(@PathVariable Long[] resultIds) {
        log.info("删除核算结果，resultIds={}", (Object) resultIds);
        try {
            boolean success = resultService.deleteResultByIds(resultIds);
            return success ? R.ok("删除成功") : R.fail("删除失败");
        } catch (Exception e) {
            log.error("删除核算结果失败", e);
            return R.fail("删除核算结果失败：" + e.getMessage());
        }
    }
}
