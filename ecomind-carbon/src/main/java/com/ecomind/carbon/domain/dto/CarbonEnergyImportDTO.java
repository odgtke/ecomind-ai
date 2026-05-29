package com.ecomind.carbon.domain.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 能耗数据批量导入 DTO
 */
@Data
public class CarbonEnergyImportDTO {

    /** 能源类型（电力/天然气/柴油/汽油/热力/水） */
    private String energyType;

    /** 消耗量 */
    private BigDecimal meterReading;

    /** 计量单位（kWh/m³/L/t） */
    private String unit;

    /** 读数时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date readingTime;

    /** 数据来源（电表/燃气表/手工录入） */
    private String dataSource;

    /** 备注 */
    private String remark;
}
