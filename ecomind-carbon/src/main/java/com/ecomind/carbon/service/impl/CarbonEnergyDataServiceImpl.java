package com.ecomind.carbon.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ecomind.carbon.domain.CarbonEnergyData;
import com.ecomind.carbon.domain.dto.CarbonEnergyImportDTO;
import com.ecomind.carbon.mapper.CarbonEnergyDataMapper;
import com.ecomind.carbon.service.ICarbonEnergyDataService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.text.SimpleDateFormat;
import java.util.*;

/**
 * 能耗数据 业务层处理
 */
@Service
public class CarbonEnergyDataServiceImpl extends ServiceImpl<CarbonEnergyDataMapper, CarbonEnergyData> implements ICarbonEnergyDataService {

    @Autowired
    private CarbonEnergyDataMapper energyDataMapper;

    @Override
    public List<CarbonEnergyData> selectEnergyDataList(CarbonEnergyData energyData) {
        return energyDataMapper.selectEnergyDataList(energyData);
    }

    @Override
    public List<CarbonEnergyData> selectByEnterpriseAndPeriod(Long enterpriseId, Date startTime, Date endTime) {
        return energyDataMapper.selectByEnterpriseAndPeriod(enterpriseId, startTime, endTime);
    }

    @Override
    public boolean insertEnergyData(CarbonEnergyData energyData) {
        return energyDataMapper.insertEnergyData(energyData) > 0;
    }

    @Override
    public boolean updateEnergyData(CarbonEnergyData energyData) {
        return energyDataMapper.updateEnergyData(energyData) > 0;
    }

    @Override
    public boolean deleteEnergyDataByIds(Long[] dataIds) {
        return energyDataMapper.deleteEnergyDataByIds(dataIds) > 0;
    }

    @Override
    @Transactional
    public Map<String, Object> importEnergyData(Long enterpriseId, List<CarbonEnergyImportDTO> dataList, String createBy) {
        String batchNo = generateBatchNo();
        int successCount = 0;
        int failCount = 0;
        List<String> errorMessages = new ArrayList<>();

        List<CarbonEnergyData> batchList = new ArrayList<>();
        for (int i = 0; i < dataList.size(); i++) {
            CarbonEnergyImportDTO dto = dataList.get(i);
            try {
                CarbonEnergyData energyData = new CarbonEnergyData();
                BeanUtils.copyProperties(dto, energyData);
                energyData.setEnterpriseId(enterpriseId);
                energyData.setBatchNo(batchNo);
                energyData.setDataSource("import");
                energyData.setDataQuality("1");
                energyData.setConfidence(new java.math.BigDecimal("100.00"));
                energyData.setStatus("0");
                energyData.setCreateBy(createBy);
                batchList.add(energyData);
                successCount++;
            } catch (Exception e) {
                failCount++;
                errorMessages.add("Row " + (i + 2) + ": " + e.getMessage());
            }
        }

        if (!batchList.isEmpty()) {
            energyDataMapper.batchInsertEnergyData(batchList);
        }

        Map<String, Object> result = new HashMap<>();
        result.put("batchNo", batchNo);
        result.put("successCount", successCount);
        result.put("failCount", failCount);
        result.put("errorMessages", errorMessages);
        return result;
    }

    @Override
    public String generateBatchNo() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
        return "IMP" + sdf.format(new Date()) + String.format("%04d", new Random().nextInt(10000));
    }
}
