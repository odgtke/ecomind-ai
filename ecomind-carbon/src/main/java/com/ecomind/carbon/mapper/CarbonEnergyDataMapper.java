package com.ecomind.carbon.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ecomind.carbon.domain.CarbonEnergyData;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

/**
 * 能耗数据Mapper
 */
public interface CarbonEnergyDataMapper extends BaseMapper<CarbonEnergyData> {

    /**
     * 查询能耗数据列表
     */
    List<CarbonEnergyData> selectEnergyDataList(CarbonEnergyData energyData);

    /**
     * 根据企业和时间范围查询能耗数据
     */
    List<CarbonEnergyData> selectByEnterpriseAndPeriod(@Param("enterpriseId") Long enterpriseId,
                                                        @Param("startTime") Date startTime,
                                                        @Param("endTime") Date endTime);

    /**
     * 根据批次号查询能耗数据
     */
    List<CarbonEnergyData> selectByBatchNo(String batchNo);

    /**
     * 批量新增能耗数据
     */
    int batchInsertEnergyData(@Param("list") List<CarbonEnergyData> list);

    /**
     * 新增能耗数据
     */
    int insertEnergyData(CarbonEnergyData energyData);

    /**
     * 修改能耗数据
     */
    int updateEnergyData(CarbonEnergyData energyData);

    /**
     * 删除能耗数据
     */
    int deleteEnergyDataById(Long dataId);

    /**
     * 批量删除能耗数据
     */
    int deleteEnergyDataByIds(Long[] dataIds);
}
