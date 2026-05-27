package com.ecomind.system.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ecomind.common.core.domain.R;
import com.ecomind.system.domain.SysDictData;
import com.ecomind.system.service.ISysDictDataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 字典数据信息
 */
@RestController
@RequestMapping("/system/dict/data")
public class SysDictDataController {

    @Autowired
    private ISysDictDataService dictDataService;

    /**
     * 获取字典数据列表
     */
    @GetMapping("/list")
    public R<Page<SysDictData>> list(SysDictData dictData,
                                     @RequestParam(defaultValue = "1") Integer pageNum,
                                     @RequestParam(defaultValue = "10") Integer pageSize) {
        List<SysDictData> list = dictDataService.selectDictDataList(dictData);
        Page<SysDictData> page = new Page<>(pageNum, pageSize);
        page.setRecords(list);
        page.setTotal(list.size());
        return R.ok(page);
    }

    /**
     * 根据字典类型查询字典数据信息
     */
    @GetMapping(value = "/type/{dictType}")
    public R<List<SysDictData>> dictType(@PathVariable String dictType) {
        List<SysDictData> data = dictDataService.selectDictDataByType(dictType);
        return R.ok(data);
    }

    /**
     * 查询字典数据详细
     */
    @GetMapping(value = "/{dictCode}")
    public R<SysDictData> getInfo(@PathVariable Long dictCode) {
        return R.ok(dictDataService.selectDictDataById(dictCode));
    }

    /**
     * 新增字典数据
     */
    @PostMapping
    public R<Void> add(@RequestBody SysDictData dictData) {
        return dictDataService.insertDictData(dictData) ? R.ok("新增成功") : R.fail("新增失败");
    }

    /**
     * 修改字典数据
     */
    @PutMapping
    public R<Void> edit(@RequestBody SysDictData dictData) {
        return dictDataService.updateDictData(dictData) ? R.ok("修改成功") : R.fail("修改失败");
    }

    /**
     * 删除字典数据
     */
    @DeleteMapping("/{dictCodes}")
    public R<Void> remove(@PathVariable Long[] dictCodes) {
        return dictDataService.deleteDictDataByIds(dictCodes) ? R.ok("删除成功") : R.fail("删除失败");
    }
}
