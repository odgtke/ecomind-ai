package com.ecomind.carbon.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ecomind.carbon.domain.CarbonEmissionSource;

import java.util.List;

/**
 * 排放源 业务层
 */
public interface ICarbonEmissionSourceService extends IService<CarbonEmissionSource> {

    /**
     * 查询排放源列表
     */
    List<CarbonEmissionSource> selectSourceList(CarbonEmissionSource source);

    /**
     * 根据类型查询排放源
     */
    List<CarbonEmissionSource> selectBySourceType(String sourceType);

    /**
     * 校验排放源编码是否唯一
     */
    boolean checkCodeUnique(CarbonEmissionSource source);

    /**
     * 新增排放源
     */
    boolean insertSource(CarbonEmissionSource source);

    /**
     * 修改排放源
     */
    boolean updateSource(CarbonEmissionSource source);

    /**
     * 删除排放源
     */
    boolean deleteSourceByIds(Long[] sourceIds);
}
