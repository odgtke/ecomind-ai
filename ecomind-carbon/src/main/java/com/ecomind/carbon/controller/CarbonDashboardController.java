package com.ecomind.carbon.controller;

import com.ecomind.common.core.domain.R;
import com.ecomind.carbon.domain.CarbonCalculationResult;
import com.ecomind.carbon.domain.vo.CarbonDashboardSummary;
import com.ecomind.carbon.domain.vo.CarbonDashboardTrend;
import com.ecomind.carbon.service.ICarbonCalculationResultService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 碳核算仪表盘
 */
@RestController
@RequestMapping("/carbon/dashboard")
public class CarbonDashboardController {

    @Autowired
    private ICarbonCalculationResultService resultService;

    /**
     * 获取碳核算汇总数据
     */
    @GetMapping("/summary")
    public R<CarbonDashboardSummary> summary(@RequestParam Long enterpriseId,
                                              @RequestParam(defaultValue = "monthly") String periodType) {
        CarbonDashboardSummary summary = resultService.selectDashboardSummary(enterpriseId, periodType);
        return R.ok(summary);
    }

    /**
     * 获取排放趋势分析
     */
    @GetMapping("/trend")
    public R<List<CarbonDashboardTrend>> trend(@RequestParam Long enterpriseId,
                                                @RequestParam(defaultValue = "monthly") String periodType,
                                                @RequestParam(defaultValue = "12") Integer limit) {
        List<CarbonDashboardTrend> trendData = resultService.selectTrendData(enterpriseId, periodType, limit);
        return R.ok(trendData);
    }

    /**
     * 获取 Scope 1/2/3 排放结构
     */
    @GetMapping("/scope-structure")
    public R<List<CarbonCalculationResult>> scopeStructure(@RequestParam Long enterpriseId,
                                                            @RequestParam(defaultValue = "monthly") String periodType) {
        List<CarbonCalculationResult> structure = resultService.selectScopeStructure(enterpriseId, periodType);
        return R.ok(structure);
    }

    /**
     * 获取数据质量评分
     */
    @GetMapping("/data-quality")
    public R<Void> dataQuality() {
        // Data quality is included in the calculation response
        // This endpoint can be extended to return standalone quality metrics
        return R.ok();
    }

    /**
     * 获取异常数据列表
     */
    @GetMapping("/anomalies")
    public R<Void> anomalies() {
        // Anomaly detection is done during calculation
        // This endpoint can be extended to return stored anomalies
        return R.ok();
    }
}
