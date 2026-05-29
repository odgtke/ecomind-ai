package com.ecomind.carbon.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ecomind.carbon.domain.CarbonCalculationResult;
import com.ecomind.carbon.domain.vo.CarbonDashboardSummary;
import com.ecomind.carbon.domain.vo.CarbonDashboardTrend;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

/**
 * 碳核算结果Mapper
 */
public interface CarbonCalculationResultMapper extends BaseMapper<CarbonCalculationResult> {

    /**
     * 查询核算结果列表
     */
    List<CarbonCalculationResult> selectResultList(CarbonCalculationResult result);

    /**
     * 根据企业ID和周期范围查询核算结果
     */
    List<CarbonCalculationResult> selectByEnterpriseAndPeriod(@Param("enterpriseId") Long enterpriseId,
                                                               @Param("startTime") Date startTime,
                                                               @Param("endTime") Date endTime);

    /**
     * 查询仪表盘汇总数据
     */
    CarbonDashboardSummary selectDashboardSummary(@Param("enterpriseId") Long enterpriseId,
                                                   @Param("periodType") String periodType);

    /**
     * 查询排放趋势数据
     */
    List<CarbonDashboardTrend> selectTrendData(@Param("enterpriseId") Long enterpriseId,
                                                @Param("periodType") String periodType,
                                                @Param("limit") Integer limit);

    /**
     * 按Scope类型统计排放量
     */
    List<CarbonCalculationResult> selectScopeStructure(@Param("enterpriseId") Long enterpriseId,
                                                        @Param("periodType") String periodType);

    /**
     * 新增核算结果
     */
    int insertResult(CarbonCalculationResult result);

    /**
     * 批量新增核算结果
     */
    int batchInsertResult(@Param("list") List<CarbonCalculationResult> list);

    /**
     * 修改核算结果
     */
    int updateResult(CarbonCalculationResult result);

    /**
     * 删除核算结果
     */
    int deleteResultById(Long resultId);

    /**
     * 批量删除核算结果
     */
    int deleteResultByIds(Long[] resultIds);
}
