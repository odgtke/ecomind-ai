package com.ecomind.carbon.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ecomind.carbon.domain.CarbonEnergyData;
import com.ecomind.carbon.domain.dto.CarbonEnergyImportDTO;

import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 能耗数据 业务层
 */
public interface ICarbonEnergyDataService extends IService<CarbonEnergyData> {

    /**
     * 查询能耗数据列表
     */
    List<CarbonEnergyData> selectEnergyDataList(CarbonEnergyData energyData);

    /**
     * 根据企业和时间范围查询能耗数据
     */
    List<CarbonEnergyData> selectByEnterpriseAndPeriod(Long enterpriseId, Date startTime, Date endTime);

    /**
     * 新增能耗数据
     */
    boolean insertEnergyData(CarbonEnergyData energyData);

    /**
     * 修改能耗数据
     */
    boolean updateEnergyData(CarbonEnergyData energyData);

    /**
     * 删除能耗数据
     */
    boolean deleteEnergyDataByIds(Long[] dataIds);

    /**
     * 批量导入能耗数据
     */
    Map<String, Object> importEnergyData(Long enterpriseId, List<CarbonEnergyImportDTO> dataList, String createBy);

    /**
     * 生成导入批次号
     */
    String generateBatchNo();
}
