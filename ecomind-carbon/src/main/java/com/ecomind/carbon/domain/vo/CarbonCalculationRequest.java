package com.ecomind.carbon.domain.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * 碳核算请求 DTO
 */
@Data
public class CarbonCalculationRequest {

    /** 企业ID */
    private Long enterpriseId;

    /** Scope类型列表（["Scope1", "Scope2"]） */
    private List<String> scopeTypes;

    /** 周期开始 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date periodStart;

    /** 周期结束 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date periodEnd;

    /** 核算方法学（GHG_Protocol/ISO14064） */
    private String calculationMethod;
}
