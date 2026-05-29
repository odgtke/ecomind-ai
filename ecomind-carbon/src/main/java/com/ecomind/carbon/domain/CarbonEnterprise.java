package com.ecomind.carbon.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ecomind.common.core.domain.BaseEntity;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

/**
 * 企业信息表 carbon_enterprise
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("carbon_enterprise")
public class CarbonEnterprise extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /** 企业ID */
    @TableId(type = IdType.AUTO)
    private Long enterpriseId;

    /** 企业名称 */
    private String enterpriseName;

    /** 统一社会信用代码 */
    private String enterpriseCode;

    /** 行业类型 */
    private String industryType;

    /** 地区编码 */
    private String regionCode;

    /** 详细地址 */
    private String address;

    /** 联系人 */
    private String contactName;

    /** 联系电话 */
    private String contactPhone;

    /** 法人代表 */
    private String legalPerson;

    /** 注册资本(万元) */
    private BigDecimal registeredCapital;

    /** 员工人数 */
    private Integer employeeCount;

    /** Scope1排放边界说明 */
    private String scope1Boundary;

    /** Scope2排放边界说明 */
    private String scope2Boundary;

    /** Scope3排放边界说明 */
    private String scope3Boundary;

    /** 状态（0正常 1停用） */
    private String status;

    /** 删除标志（0代表存在 2代表删除） */
    private String delFlag;
}
