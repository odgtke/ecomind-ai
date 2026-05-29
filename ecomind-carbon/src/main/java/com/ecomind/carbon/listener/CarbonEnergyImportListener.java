package com.ecomind.carbon.listener;

import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.read.listener.ReadListener;
import com.ecomind.carbon.domain.dto.CarbonEnergyImportDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;

/**
 * 能耗数据 Excel 导入监听器
 */
public class CarbonEnergyImportListener implements ReadListener<CarbonEnergyImportDTO> {

    private static final Logger log = LoggerFactory.getLogger(CarbonEnergyImportListener.class);

    private final List<CarbonEnergyImportDTO> dataList = new ArrayList<>();
    private final List<String> errorMessages = new ArrayList<>();
    private int rowNum = 0;

    @Override
    public void invoke(CarbonEnergyImportDTO data, AnalysisContext context) {
        rowNum++;
        try {
            // Validate required fields
            if (data.getEnergyType() == null || data.getEnergyType().trim().isEmpty()) {
                errorMessages.add("Row " + (rowNum + 1) + ": 能源类型不能为空");
                return;
            }
            if (data.getMeterReading() == null) {
                errorMessages.add("Row " + (rowNum + 1) + ": 消耗量不能为空");
                return;
            }
            if (data.getUnit() == null || data.getUnit().trim().isEmpty()) {
                errorMessages.add("Row " + (rowNum + 1) + ": 单位不能为空");
                return;
            }
            if (data.getReadingTime() == null) {
                errorMessages.add("Row " + (rowNum + 1) + ": 读数时间不能为空");
                return;
            }

            dataList.add(data);
        } catch (Exception e) {
            errorMessages.add("Row " + (rowNum + 1) + ": " + e.getMessage());
            log.error("Error parsing row {}: {}", rowNum + 1, e.getMessage());
        }
    }

    @Override
    public void doAfterAllAnalysed(AnalysisContext context) {
        log.info("Import completed. Success: {}, Failed: {}", dataList.size(), errorMessages.size());
    }

    public List<CarbonEnergyImportDTO> getDataList() {
        return dataList;
    }

    public List<String> getErrorMessages() {
        return errorMessages;
    }
}
