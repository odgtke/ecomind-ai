package com.ecomind.carbon.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ecomind.carbon.domain.CarbonEnterprise;

import java.util.List;

/**
 * 企业信息 业务层
 */
public interface ICarbonEnterpriseService extends IService<CarbonEnterprise> {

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
    boolean checkCodeUnique(CarbonEnterprise enterprise);

    /**
     * 新增企业
     */
    boolean insertEnterprise(CarbonEnterprise enterprise);

    /**
     * 修改企业
     */
    boolean updateEnterprise(CarbonEnterprise enterprise);

    /**
     * 删除企业
     */
    boolean deleteEnterpriseByIds(Long[] enterpriseIds);
}
