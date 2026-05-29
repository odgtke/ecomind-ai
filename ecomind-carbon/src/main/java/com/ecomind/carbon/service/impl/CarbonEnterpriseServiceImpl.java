package com.ecomind.carbon.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ecomind.carbon.domain.CarbonEnterprise;
import com.ecomind.carbon.mapper.CarbonEnterpriseMapper;
import com.ecomind.carbon.service.ICarbonEnterpriseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 企业信息 业务层处理
 */
@Service
public class CarbonEnterpriseServiceImpl extends ServiceImpl<CarbonEnterpriseMapper, CarbonEnterprise> implements ICarbonEnterpriseService {

    @Autowired
    private CarbonEnterpriseMapper enterpriseMapper;

    @Override
    public List<CarbonEnterprise> selectEnterpriseList(CarbonEnterprise enterprise) {
        return enterpriseMapper.selectEnterpriseList(enterprise);
    }

    @Override
    public CarbonEnterprise selectEnterpriseById(Long enterpriseId) {
        return enterpriseMapper.selectEnterpriseById(enterpriseId);
    }

    @Override
    public boolean checkCodeUnique(CarbonEnterprise enterprise) {
        Long enterpriseId = enterprise.getEnterpriseId() == null ? -1L : enterprise.getEnterpriseId();
        CarbonEnterprise info = enterpriseMapper.checkCodeUnique(enterprise.getEnterpriseCode());
        return info == null || info.getEnterpriseId().equals(enterpriseId);
    }

    @Override
    public boolean insertEnterprise(CarbonEnterprise enterprise) {
        return enterpriseMapper.insertEnterprise(enterprise) > 0;
    }

    @Override
    public boolean updateEnterprise(CarbonEnterprise enterprise) {
        return enterpriseMapper.updateEnterprise(enterprise) > 0;
    }

    @Override
    public boolean deleteEnterpriseByIds(Long[] enterpriseIds) {
        return enterpriseMapper.deleteEnterpriseByIds(enterpriseIds) > 0;
    }
}
