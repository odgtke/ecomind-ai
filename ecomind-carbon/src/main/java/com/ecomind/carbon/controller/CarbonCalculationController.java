package com.ecomind.carbon.controller;

import com.ecomind.common.core.domain.R;
import com.ecomind.carbon.domain.vo.CarbonCalculationRequest;
import com.ecomind.carbon.domain.vo.CarbonCalculationResponse;
import com.ecomind.carbon.service.ICarbonCalculationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 碳核算
 */
@RestController
@RequestMapping("/carbon/calculate")
public class CarbonCalculationController {

    @Autowired
    private ICarbonCalculationService calculationService;

    /**
     * 执行碳核算
     */
    @PostMapping
    public R<CarbonCalculationResponse> execute(@RequestBody CarbonCalculationRequest request) {
        // TODO: Get current user from security context
        String createBy = "admin";
        CarbonCalculationResponse response = calculationService.calculate(request, createBy);
        return R.ok(response);
    }

    /**
     * 查询核算任务状态
     */
    @GetMapping("/status/{taskId}")
    public R<String> getStatus(@PathVariable String taskId) {
        // For async mode, this would return task progress
        return R.ok("completed");
    }
}
