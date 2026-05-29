package com.ecomind.carbon.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 碳核算结果明细表 carbon_calculation_detail
 */
@Data
@TableName("carbon_calculation_detail")
public class CarbonCalculationDetail {

    private static final long serialVersionUID = 1L;

    /** 明细ID */
    @TableId(type = IdType.AUTO)
    private Long detailId;

    /** 核算结果ID */
    private Long resultId;

    /** 关联能耗数据ID */
    private Long energyDataId;

    /** 关联排放因子ID */
    private Long factorId;

    /** 活动水平数据 */
    private BigDecimal activityValue;

    /** 排放量(tCO2e) */
    private BigDecimal emissionValue;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;
}
