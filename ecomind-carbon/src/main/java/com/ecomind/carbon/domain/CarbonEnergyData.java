package com.ecomind.carbon.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ecomind.common.core.domain.BaseEntity;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 能耗数据采集表 carbon_energy_data
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("carbon_energy_data")
public class CarbonEnergyData extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /** 数据ID */
    @TableId(type = IdType.AUTO)
    private Long dataId;

    /** 企业ID */
    private Long enterpriseId;

    /** 排放源ID */
    private Long sourceId;

    /** 数据来源（manual手工/import导入/iot采集/api推送） */
    private String dataSource;

    /** 数据源设备ID */
    private String sourceDeviceId;

    /** 能源类型（电力/天然气/柴油/汽油/热力/水/煤/生物质等） */
    private String energyType;

    /** 表计读数/消耗量 */
    private BigDecimal meterReading;

    /** 计量单位（kWh/m³/L/t等） */
    private String unit;

    /** 读数时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date readingTime;

    /** 批次号（用于批量导入追溯） */
    private String batchNo;

    /** 数据质量（1实测 2估算 3缺省） */
    private String dataQuality;

    /** 置信度(%) */
    private BigDecimal confidence;

    /** 状态（0正常 1异常 2已驳回） */
    private String status;

    /** 删除标志（0代表存在 2代表删除） */
    private String delFlag;
}
