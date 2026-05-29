package com.ecomind.carbon.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ecomind.carbon.domain.CarbonCalculationDetail;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 碳核算明细Mapper
 */
public interface CarbonCalculationDetailMapper extends BaseMapper<CarbonCalculationDetail> {

    /**
     * 根据核算结果ID查询明细列表
     */
    List<CarbonCalculationDetail> selectByResultId(Long resultId);

    /**
     * 根据能耗数据ID查询明细
     */
    List<CarbonCalculationDetail> selectByEnergyDataId(Long energyDataId);

    /**
     * 批量新增核算明细
     */
    int batchInsertDetail(@Param("list") List<CarbonCalculationDetail> list);

    /**
     * 新增核算明细
     */
    int insertDetail(CarbonCalculationDetail detail);

    /**
     * 删除核算明细
     */
    int deleteDetailById(Long detailId);

    /**
     * 根据结果ID删除明细
     */
    int deleteDetailByResultId(Long resultId);
}
