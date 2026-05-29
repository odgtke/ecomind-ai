package com.ecomind.carbon.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ecomind.carbon.domain.CarbonEmissionFactor;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 排放因子Mapper
 */
public interface CarbonEmissionFactorMapper extends BaseMapper<CarbonEmissionFactor> {

    /**
     * 查询排放因子列表
     */
    List<CarbonEmissionFactor> selectFactorList(CarbonEmissionFactor factor);

    /**
     * 根据条件匹配排放因子（优先匹配：类型+地区+年份）
     */
    CarbonEmissionFactor selectBestMatchFactor(@Param("energyType") String energyType,
                                                @Param("region") String region,
                                                @Param("year") Integer year);

    /**
     * 根据分类和地区查询因子列表
     */
    List<CarbonEmissionFactor> selectByCategoryAndRegion(@Param("category") String category,
                                                          @Param("region") String region);

    /**
     * 校验因子编码是否唯一
     */
    CarbonEmissionFactor checkCodeUnique(String factorCode);

    /**
     * 新增排放因子
     */
    int insertFactor(CarbonEmissionFactor factor);

    /**
     * 修改排放因子
     */
    int updateFactor(CarbonEmissionFactor factor);

    /**
     * 删除排放因子
     */
    int deleteFactorById(Long factorId);

    /**
     * 批量删除排放因子
     */
    int deleteFactorByIds(Long[] factorIds);
}
