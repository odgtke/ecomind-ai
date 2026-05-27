package com.ecomind.system.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ecomind.common.core.domain.R;
import com.ecomind.system.domain.SysConfig;
import com.ecomind.system.service.ISysConfigService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 参数配置信息
 */
@RestController
@RequestMapping("/system/config")
public class SysConfigController {

    @Autowired
    private ISysConfigService configService;

    /**
     * 获取参数配置列表
     */
    @GetMapping("/list")
    public R<Page<SysConfig>> list(SysConfig config,
                                   @RequestParam(defaultValue = "1") Integer pageNum,
                                   @RequestParam(defaultValue = "10") Integer pageSize) {
        List<SysConfig> list = configService.selectConfigList(config);
        Page<SysConfig> page = new Page<>(pageNum, pageSize);
        page.setRecords(list);
        page.setTotal(list.size());
        return R.ok(page);
    }

    /**
     * 根据参数编号获取详细信息
     */
    @GetMapping(value = "/{configId}")
    public R<SysConfig> getInfo(@PathVariable Long configId) {
        return R.ok(configService.selectConfigById(configId));
    }

    /**
     * 根据参数键名查询参数值
     */
    @GetMapping(value = "/configKey/{configKey}")
    public R<String> getConfigKey(@PathVariable String configKey) {
        String value = configService.selectConfigByKey(configKey);
        return R.ok(value);
    }

    /**
     * 新增参数配置
     */
    @PostMapping
    public R<Void> add(@RequestBody SysConfig config) {
        if (!configService.checkConfigKeyUnique(config)) {
            return R.fail("新增参数'" + config.getConfigName() + "'失败，参数键名已存在");
        }
        return configService.insertConfig(config) ? R.ok("新增成功") : R.fail("新增失败");
    }

    /**
     * 修改参数配置
     */
    @PutMapping
    public R<Void> edit(@RequestBody SysConfig config) {
        if (!configService.checkConfigKeyUnique(config)) {
            return R.fail("修改参数'" + config.getConfigName() + "'失败，参数键名已存在");
        }
        return configService.updateConfig(config) ? R.ok("修改成功") : R.fail("修改失败");
    }

    /**
     * 删除参数配置
     */
    @DeleteMapping("/{configIds}")
    public R<Void> remove(@PathVariable Long[] configIds) {
        return configService.deleteConfigByIds(configIds) ? R.ok("删除成功") : R.fail("删除失败");
    }
}
