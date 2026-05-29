package com.ecomind.carbon.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ecomind.common.core.domain.R;
import com.ecomind.carbon.domain.CarbonEnterprise;
import com.ecomind.carbon.service.ICarbonEnterpriseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 企业信息
 */
@RestController
@RequestMapping("/carbon/enterprise")
public class CarbonEnterpriseController {

    @Autowired
    private ICarbonEnterpriseService enterpriseService;

    /**
     * 获取企业列表
     */
    @GetMapping("/list")
    public R<Page<CarbonEnterprise>> list(CarbonEnterprise enterprise,
                                           @RequestParam(defaultValue = "1") Integer pageNum,
                                           @RequestParam(defaultValue = "10") Integer pageSize) {
        List<CarbonEnterprise> list = enterpriseService.selectEnterpriseList(enterprise);
        Page<CarbonEnterprise> page = new Page<>(pageNum, pageSize);
        page.setRecords(list);
        page.setTotal(list.size());
        return R.ok(page);
    }

    /**
     * 根据企业编号获取详细信息
     */
    @GetMapping(value = {"/", "/{enterpriseId}"})
    public R<CarbonEnterprise> getInfo(@PathVariable(value = "enterpriseId", required = false) Long enterpriseId) {
        if (enterpriseId != null) {
            return R.ok(enterpriseService.selectEnterpriseById(enterpriseId));
        }
        return R.ok();
    }

    /**
     * 新增企业
     */
    @PostMapping
    public R<Void> add(@RequestBody CarbonEnterprise enterprise) {
        if (!enterpriseService.checkCodeUnique(enterprise)) {
            return R.fail("新增企业'" + enterprise.getEnterpriseName() + "'失败，统一社会信用代码已存在");
        }
        return enterpriseService.insertEnterprise(enterprise) ? R.ok("新增成功") : R.fail("新增失败");
    }

    /**
     * 修改企业
     */
    @PutMapping
    public R<Void> edit(@RequestBody CarbonEnterprise enterprise) {
        if (!enterpriseService.checkCodeUnique(enterprise)) {
            return R.fail("修改企业'" + enterprise.getEnterpriseName() + "'失败，统一社会信用代码已存在");
        }
        return enterpriseService.updateEnterprise(enterprise) ? R.ok("修改成功") : R.fail("修改失败");
    }

    /**
     * 删除企业
     */
    @DeleteMapping("/{enterpriseIds}")
    public R<Void> remove(@PathVariable Long[] enterpriseIds) {
        return enterpriseService.deleteEnterpriseByIds(enterpriseIds) ? R.ok("删除成功") : R.fail("删除失败");
    }
}
