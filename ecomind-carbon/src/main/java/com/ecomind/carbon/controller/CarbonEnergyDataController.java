package com.ecomind.carbon.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ecomind.common.core.domain.R;
import com.ecomind.carbon.domain.CarbonEnergyData;
import com.ecomind.carbon.domain.dto.CarbonEnergyImportDTO;
import com.ecomind.carbon.service.ICarbonEnergyDataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 能耗数据
 */
@RestController
@RequestMapping("/carbon/energy-data")
public class CarbonEnergyDataController {

    @Autowired
    private ICarbonEnergyDataService energyDataService;

    /**
     * 获取能耗数据列表
     */
    @GetMapping("/list")
    public R<Page<CarbonEnergyData>> list(CarbonEnergyData energyData,
                                           @RequestParam(defaultValue = "1") Integer pageNum,
                                           @RequestParam(defaultValue = "10") Integer pageSize) {
        List<CarbonEnergyData> list = energyDataService.selectEnergyDataList(energyData);
        Page<CarbonEnergyData> page = new Page<>(pageNum, pageSize);
        page.setRecords(list);
        page.setTotal(list.size());
        return R.ok(page);
    }

    /**
     * 根据数据编号获取详细信息
     */
    @GetMapping(value = {"/", "/{dataId}"})
    public R<CarbonEnergyData> getInfo(@PathVariable(value = "dataId", required = false) Long dataId) {
        if (dataId != null) {
            return R.ok(energyDataService.getById(dataId));
        }
        return R.ok();
    }

    /**
     * 新增能耗数据
     */
    @PostMapping
    public R<Void> add(@RequestBody CarbonEnergyData energyData) {
        return energyDataService.insertEnergyData(energyData) ? R.ok("新增成功") : R.fail("新增失败");
    }

    /**
     * 修改能耗数据
     */
    @PutMapping
    public R<Void> edit(@RequestBody CarbonEnergyData energyData) {
        return energyDataService.updateEnergyData(energyData) ? R.ok("修改成功") : R.fail("修改失败");
    }

    /**
     * 删除能耗数据
     */
    @DeleteMapping("/{dataIds}")
    public R<Void> remove(@PathVariable Long[] dataIds) {
        return energyDataService.deleteEnergyDataByIds(dataIds) ? R.ok("删除成功") : R.fail("删除失败");
    }

    /**
     * 批量导入能耗数据
     */
    @PostMapping("/import")
    public R<Map<String, Object>> importData(@RequestParam Long enterpriseId,
                                              @RequestBody List<CarbonEnergyImportDTO> dataList,
                                              @RequestParam String createBy) {
        Map<String, Object> result = energyDataService.importEnergyData(enterpriseId, dataList, createBy);
        return R.ok(result);
    }

    /**
     * 下载导入模板
     */
    @GetMapping("/import/template")
    public R<String> getImportTemplate() {
        // Return template structure description
        return R.ok("能源类型,消耗量,单位,读数时间,数据来源,备注");
    }

    /**
     * IoT数据推送接口（预留）
     */
    @PostMapping("/iot/push")
    public R<Void> iotPush(@RequestBody CarbonEnergyData energyData) {
        energyData.setDataSource("iot");
        return energyDataService.insertEnergyData(energyData) ? R.ok("推送成功") : R.fail("推送失败");
    }
}
