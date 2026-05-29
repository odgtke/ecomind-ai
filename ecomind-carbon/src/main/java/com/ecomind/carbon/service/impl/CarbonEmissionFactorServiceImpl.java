package com.ecomind.carbon.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ecomind.carbon.domain.CarbonEmissionFactor;
import com.ecomind.carbon.mapper.CarbonEmissionFactorMapper;
import com.ecomind.carbon.service.ICarbonEmissionFactorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * 排放因子 业务层处理
 */
@Service
public class CarbonEmissionFactorServiceImpl extends ServiceImpl<CarbonEmissionFactorMapper, CarbonEmissionFactor> implements ICarbonEmissionFactorService {

    private static final String FACTOR_CACHE_KEY = "carbon:factor:%s:%s:%s";

    @Autowired
    private CarbonEmissionFactorMapper factorMapper;

    @Autowired(required = false)
    private RedisTemplate<String, Object> redisTemplate;

    @Override
    public List<CarbonEmissionFactor> selectFactorList(CarbonEmissionFactor factor) {
        return factorMapper.selectFactorList(factor);
    }

    @Override
    public CarbonEmissionFactor selectBestMatchFactor(String energyType, String region, Integer year) {
        // Try cache first
        if (redisTemplate != null) {
            String cacheKey = String.format(FACTOR_CACHE_KEY, energyType, region != null ? region : "default", year != null ? year : "latest");
            Object cached = redisTemplate.opsForValue().get(cacheKey);
            if (cached != null) {
                return (CarbonEmissionFactor) cached;
            }
        }

        CarbonEmissionFactor factor = factorMapper.selectBestMatchFactor(energyType, region, year);

        // Cache result
        if (redisTemplate != null && factor != null) {
            String cacheKey = String.format(FACTOR_CACHE_KEY, energyType, region != null ? region : "default", year != null ? year : "latest");
            redisTemplate.opsForValue().set(cacheKey, factor, 24, TimeUnit.HOURS);
        }

        return factor;
    }

    @Override
    public List<CarbonEmissionFactor> selectByCategoryAndRegion(String category, String region) {
        return factorMapper.selectByCategoryAndRegion(category, region);
    }

    @Override
    public boolean checkCodeUnique(CarbonEmissionFactor factor) {
        Long factorId = factor.getFactorId() == null ? -1L : factor.getFactorId();
        CarbonEmissionFactor info = factorMapper.checkCodeUnique(factor.getFactorCode());
        return info == null || info.getFactorId().equals(factorId);
    }

    @Override
    public boolean insertFactor(CarbonEmissionFactor factor) {
        return factorMapper.insertFactor(factor) > 0;
    }

    @Override
    public boolean updateFactor(CarbonEmissionFactor factor) {
        clearFactorCache(factor.getCategory(), factor.getRegion(), factor.getYear());
        return factorMapper.updateFactor(factor) > 0;
    }

    @Override
    public boolean deleteFactorByIds(Long[] factorIds) {
        return factorMapper.deleteFactorByIds(factorIds) > 0;
    }

    @Override
    public void clearFactorCache(String category, String region, Integer year) {
        if (redisTemplate != null) {
            String cacheKey = String.format(FACTOR_CACHE_KEY,
                    category != null ? category : "*",
                    region != null ? region : "*",
                    year != null ? year : "*");
            // Use pattern delete if wildcards, otherwise direct delete
            if (cacheKey.contains("*")) {
                redisTemplate.delete(redisTemplate.keys(cacheKey));
            } else {
                redisTemplate.delete(cacheKey);
            }
        }
    }
}
