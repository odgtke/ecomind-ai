package com.ecomind.carbon.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ecomind.carbon.domain.CarbonEnterprise;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 企业信息Mapper
 */
public interface CarbonEnterpriseMapper extends BaseMapper<CarbonEnterprise> {

    /**
     * 查询企业列表
     */
    List<CarbonEnterprise> selectEnterpriseList(CarbonEnterprise enterprise);

    /**
     * 根据企业ID查询企业
     */
    CarbonEnterprise selectEnterpriseById(Long enterpriseId);

    /**
     * 校验企业信用代码是否唯一
     */
    CarbonEnterprise checkCodeUnique(String enterpriseCode);

    /**
     * 新增企业
     */
    int insertEnterprise(CarbonEnterprise enterprise);

    /**
     * 修改企业
     */
    int updateEnterprise(CarbonEnterprise enterprise);

    /**
     * 删除企业
     */
    int deleteEnterpriseById(Long enterpriseId);

    /**
     * 批量删除企业
     */
    int deleteEnterpriseByIds(Long[] enterpriseIds);
}
