package com.ecomind.carbon.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ecomind.common.core.domain.R;
import com.ecomind.carbon.domain.CarbonEmissionFactor;
import com.ecomind.carbon.service.ICarbonEmissionFactorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 排放因子库
 */
@RestController
@RequestMapping("/carbon/emission-factor")
public class CarbonEmissionFactorController {

    @Autowired
    private ICarbonEmissionFactorService factorService;

    /**
     * 获取排放因子列表
     */
    @GetMapping("/list")
    public R<Page<CarbonEmissionFactor>> list(CarbonEmissionFactor factor,
                                               @RequestParam(defaultValue = "1") Integer pageNum,
                                               @RequestParam(defaultValue = "10") Integer pageSize) {
        List<CarbonEmissionFactor> list = factorService.selectFactorList(factor);
        Page<CarbonEmissionFactor> page = new Page<>(pageNum, pageSize);
        page.setRecords(list);
        page.setTotal(list.size());
        return R.ok(page);
    }

    /**
     * 根据因子编号获取详细信息
     */
    @GetMapping(value = {"/", "/{factorId}"})
    public R<CarbonEmissionFactor> getInfo(@PathVariable(value = "factorId", required = false) Long factorId) {
        if (factorId != null) {
            return R.ok(factorService.getById(factorId));
        }
        return R.ok();
    }

    /**
     * 按分类树形展示
     */
    @GetMapping("/tree")
    public R<List<CarbonEmissionFactor>> tree(@RequestParam(required = false) String category,
                                               @RequestParam(required = false) String region) {
        List<CarbonEmissionFactor> list = factorService.selectByCategoryAndRegion(category, region);
        return R.ok(list);
    }

    /**
     * 新增排放因子
     */
    @PostMapping
    public R<Void> add(@RequestBody CarbonEmissionFactor factor) {
        if (!factorService.checkCodeUnique(factor)) {
            return R.fail("新增排放因子'" + factor.getFactorName() + "'失败，因子编码已存在");
        }
        return factorService.insertFactor(factor) ? R.ok("新增成功") : R.fail("新增失败");
    }

    /**
     * 修改排放因子
     */
    @PutMapping
    public R<Void> edit(@RequestBody CarbonEmissionFactor factor) {
        if (!factorService.checkCodeUnique(factor)) {
            return R.fail("修改排放因子'" + factor.getFactorName() + "'失败，因子编码已存在");
        }
        return factorService.updateFactor(factor) ? R.ok("修改成功") : R.fail("修改失败");
    }

    /**
     * 删除排放因子
     */
    @DeleteMapping("/{factorIds}")
    public R<Void> remove(@PathVariable Long[] factorIds) {
        return factorService.deleteFactorByIds(factorIds) ? R.ok("删除成功") : R.fail("删除失败");
    }
}
