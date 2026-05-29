package com.ecomind.carbon.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ecomind.carbon.domain.CarbonEmissionSource;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 排放源Mapper
 */
public interface CarbonEmissionSourceMapper extends BaseMapper<CarbonEmissionSource> {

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
    CarbonEmissionSource checkCodeUnique(String sourceCode);

    /**
     * 新增排放源
     */
    int insertSource(CarbonEmissionSource source);

    /**
     * 修改排放源
     */
    int updateSource(CarbonEmissionSource source);

    /**
     * 删除排放源
     */
    int deleteSourceById(Long sourceId);

    /**
     * 批量删除排放源
     */
    int deleteSourceByIds(Long[] sourceIds);
}
