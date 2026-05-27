package com.ecomind.system.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ecomind.common.core.domain.R;
import com.ecomind.system.domain.SysDictType;
import com.ecomind.system.service.ISysDictTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 字典类型信息
 */
@RestController
@RequestMapping("/system/dict/type")
public class SysDictTypeController {

    @Autowired
    private ISysDictTypeService dictTypeService;

    /**
     * 获取字典类型列表
     */
    @GetMapping("/list")
    public R<Page<SysDictType>> list(SysDictType dictType,
                                     @RequestParam(defaultValue = "1") Integer pageNum,
                                     @RequestParam(defaultValue = "10") Integer pageSize) {
        List<SysDictType> list = dictTypeService.selectDictTypeList(dictType);
        Page<SysDictType> page = new Page<>(pageNum, pageSize);
        page.setRecords(list);
        page.setTotal(list.size());
        return R.ok(page);
    }

    /**
     * 查询字典类型详细
     */
    @GetMapping(value = "/{dictId}")
    public R<SysDictType> getInfo(@PathVariable Long dictId) {
        return R.ok(dictTypeService.selectDictTypeById(dictId));
    }

    /**
     * 新增字典类型
     */
    @PostMapping
    public R<Void> add(@RequestBody SysDictType dictType) {
        if (!dictTypeService.checkDictTypeUnique(dictType)) {
            return R.fail("新增字典'" + dictType.getDictName() + "'失败，字典类型已存在");
        }
        return dictTypeService.insertDictType(dictType) ? R.ok("新增成功") : R.fail("新增失败");
    }

    /**
     * 修改字典类型
     */
    @PutMapping
    public R<Void> edit(@RequestBody SysDictType dictType) {
        if (!dictTypeService.checkDictTypeUnique(dictType)) {
            return R.fail("修改字典'" + dictType.getDictName() + "'失败，字典类型已存在");
        }
        return dictTypeService.updateDictType(dictType) ? R.ok("修改成功") : R.fail("修改失败");
    }

    /**
     * 删除字典类型
     */
    @DeleteMapping("/{dictIds}")
    public R<Void> remove(@PathVariable Long[] dictIds) {
        return dictTypeService.deleteDictTypeByIds(dictIds) ? R.ok("删除成功") : R.fail("删除失败");
    }
}
