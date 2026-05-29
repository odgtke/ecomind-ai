package com.ecomind.carbon.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ecomind.carbon.domain.CarbonEmissionFactor;

import java.util.List;

/**
 * 排放因子 业务层
 */
public interface ICarbonEmissionFactorService extends IService<CarbonEmissionFactor> {

    /**
     * 查询排放因子列表
     */
    List<CarbonEmissionFactor> selectFactorList(CarbonEmissionFactor factor);

    /**
     * 根据条件匹配最佳排放因子
     */
    CarbonEmissionFactor selectBestMatchFactor(String energyType, String region, Integer year);

    /**
     * 根据分类和地区查询因子列表
     */
    List<CarbonEmissionFactor> selectByCategoryAndRegion(String category, String region);

    /**
     * 校验因子编码是否唯一
     */
    boolean checkCodeUnique(CarbonEmissionFactor factor);

    /**
     * 新增排放因子
     */
    boolean insertFactor(CarbonEmissionFactor factor);

    /**
     * 修改排放因子
     */
    boolean updateFactor(CarbonEmissionFactor factor);

    /**
     * 删除排放因子
     */
    boolean deleteFactorByIds(Long[] factorIds);

    /**
     * 清除排放因子缓存
     */
    void clearFactorCache(String category, String region, Integer year);
}
