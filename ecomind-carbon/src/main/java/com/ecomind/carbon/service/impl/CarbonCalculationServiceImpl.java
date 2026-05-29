package com.ecomind.carbon.service.impl;

import com.ecomind.carbon.domain.CarbonCalculationDetail;
import com.ecomind.carbon.domain.CarbonCalculationResult;
import com.ecomind.carbon.domain.CarbonEnergyData;
import com.ecomind.carbon.domain.CarbonEmissionFactor;
import com.ecomind.carbon.domain.vo.CarbonCalculationRequest;
import com.ecomind.carbon.domain.vo.CarbonCalculationResponse;
import com.ecomind.carbon.mapper.CarbonCalculationDetailMapper;
import com.ecomind.carbon.mapper.CarbonCalculationResultMapper;
import com.ecomind.carbon.mapper.CarbonEnergyDataMapper;
import com.ecomind.carbon.service.ICarbonCalculationService;
import com.ecomind.carbon.service.ICarbonEmissionFactorService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.concurrent.TimeUnit;

/**
 * 碳核算核心 业务层处理
 */
@Service
public class CarbonCalculationServiceImpl implements ICarbonCalculationService {

    private static final Logger log = LoggerFactory.getLogger(CarbonCalculationServiceImpl.class);

    /** GWP values (IPCC AR6, 100-year timeframe) */
    private static final Map<String, BigDecimal> GWP_VALUES = new HashMap<>();
    static {
        GWP_VALUES.put("CO2", new BigDecimal("1"));
        GWP_VALUES.put("CH4", new BigDecimal("27.2"));
        GWP_VALUES.put("N2O", new BigDecimal("273"));
    }

    @Autowired
    private CarbonEnergyDataMapper energyDataMapper;

    @Autowired
    private ICarbonEmissionFactorService factorService;

    @Autowired
    private CarbonCalculationResultMapper resultMapper;

    @Autowired
    private CarbonCalculationDetailMapper detailMapper;

    @Autowired(required = false)
    private RedisTemplate<String, Object> redisTemplate;

    @Override
    @Transactional
    public CarbonCalculationResponse calculate(CarbonCalculationRequest request, String createBy) {
        log.info("Starting carbon calculation for enterpriseId={}, scopeTypes={}, period={} to {}",
                request.getEnterpriseId(), request.getScopeTypes(), request.getPeriodStart(), request.getPeriodEnd());

        CarbonCalculationResponse response = new CarbonCalculationResponse();
        response.setScope1Total(BigDecimal.ZERO);
        response.setScope2Total(BigDecimal.ZERO);
        response.setTotalCo2e(BigDecimal.ZERO);
        response.setCalculationDetails(new ArrayList<>());

        // Calculate by scope type
        if (request.getScopeTypes() != null) {
            for (String scopeType : request.getScopeTypes()) {
                if ("Scope1".equals(scopeType)) {
                    calculateScope1(request, response, createBy);
                } else if ("Scope2".equals(scopeType)) {
                    calculateScope2(request, response, createBy);
                }
            }
        }

        // Calculate total
        response.setTotalCo2e(response.getScope1Total().add(response.getScope2Total()));

        // Data quality evaluation
        response.setDataQualityScore(evaluateDataQuality(request.getEnterpriseId(), request.getPeriodStart(), request.getPeriodEnd()));

        // Anomaly detection
        response.setAnomalies(detectAnomalies(request.getEnterpriseId(), request.getPeriodStart(), request.getPeriodEnd()));

        log.info("Carbon calculation completed. Scope1={}, Scope2={}, Total={}",
                response.getScope1Total(), response.getScope2Total(), response.getTotalCo2e());

        return response;
    }

    @Override
    @Transactional
    public void calculateScope1(CarbonCalculationRequest request, CarbonCalculationResponse response, String createBy) {
        // Scope1: Direct emissions (fixed combustion, mobile combustion, process, fugitive)
        List<String> scope1EnergyTypes = Arrays.asList("煤炭", "天然气", "柴油", "燃料油", "汽油", "生物质");

        List<CarbonEnergyData> energyDataList = energyDataMapper.selectByEnterpriseAndPeriod(
                request.getEnterpriseId(), request.getPeriodStart(), request.getPeriodEnd());

        BigDecimal scope1Total = BigDecimal.ZERO;

        for (CarbonEnergyData energyData : energyDataList) {
            if (!scope1EnergyTypes.contains(energyData.getEnergyType())) {
                continue;
            }

            CarbonEmissionFactor factor = factorService.selectBestMatchFactor(
                    energyData.getEnergyType(), null, null);

            if (factor == null) {
                log.warn("No emission factor found for energy type: {}", energyData.getEnergyType());
                continue;
            }

            // Calculate emission: activity_data * emission_factor
            BigDecimal emissionValue = energyData.getMeterReading()
                    .multiply(factor.getFactorValue())
                    .divide(new BigDecimal("1000"), 4, RoundingMode.HALF_UP); // convert kg to tonnes

            // Create result record
            CarbonCalculationResult result = new CarbonCalculationResult();
            result.setEnterpriseId(request.getEnterpriseId());
            result.setScopeType("Scope1");
            result.setCategory(getScope1Category(energyData.getEnergyType()));
            result.setSubCategory(energyData.getEnergyType());
            result.setPeriodType("monthly");
            result.setPeriodStart(request.getPeriodStart());
            result.setPeriodEnd(request.getPeriodEnd());
            result.setActivityData(energyData.getMeterReading());
            result.setActivityUnit(energyData.getUnit());
            result.setEmissionFactor(factor.getFactorValue());
            result.setFactorUnit(factor.getUnit());
            result.setCo2Emission(emissionValue);
            result.setCh4Emission(BigDecimal.ZERO);
            result.setN2oEmission(BigDecimal.ZERO);
            result.setTotalCo2e(emissionValue);
            result.setCalculationMethod(request.getCalculationMethod() != null ? request.getCalculationMethod() : "GHG_Protocol");
            result.setCalculationStatus("calculated");
            result.setCreateBy(createBy);
            resultMapper.insertResult(result);

            // Create detail record
            CarbonCalculationDetail detail = new CarbonCalculationDetail();
            detail.setResultId(result.getResultId());
            detail.setEnergyDataId(energyData.getDataId());
            detail.setFactorId(factor.getFactorId());
            detail.setActivityValue(energyData.getMeterReading());
            detail.setEmissionValue(emissionValue);
            detailMapper.insertDetail(detail);

            // Add to response
            CarbonCalculationResponse.CalculationDetailItem item = new CarbonCalculationResponse.CalculationDetailItem();
            item.setCategory(result.getCategory());
            item.setSubCategory(result.getSubCategory());
            item.setActivityData(result.getActivityData());
            item.setActivityUnit(result.getActivityUnit());
            item.setEmissionFactor(result.getEmissionFactor());
            item.setEmissionValue(emissionValue);
            response.getCalculationDetails().add(item);

            scope1Total = scope1Total.add(emissionValue);
        }

        response.setScope1Total(scope1Total);
    }

    @Override
    @Transactional
    public void calculateScope2(CarbonCalculationRequest request, CarbonCalculationResponse response, String createBy) {
        // Scope2: Indirect emissions (purchased electricity, heat)
        List<String> scope2EnergyTypes = Arrays.asList("电力", "热力");

        List<CarbonEnergyData> energyDataList = energyDataMapper.selectByEnterpriseAndPeriod(
                request.getEnterpriseId(), request.getPeriodStart(), request.getPeriodEnd());

        BigDecimal scope2Total = BigDecimal.ZERO;

        for (CarbonEnergyData energyData : energyDataList) {
            if (!scope2EnergyTypes.contains(energyData.getEnergyType())) {
                continue;
            }

            CarbonEmissionFactor factor = factorService.selectBestMatchFactor(
                    energyData.getEnergyType(), null, null);

            if (factor == null) {
                log.warn("No emission factor found for energy type: {}", energyData.getEnergyType());
                continue;
            }

            // Calculate emission: activity_data * emission_factor
            BigDecimal emissionValue = energyData.getMeterReading()
                    .multiply(factor.getFactorValue())
                    .divide(new BigDecimal("1000"), 4, RoundingMode.HALF_UP);

            // Create result record
            CarbonCalculationResult result = new CarbonCalculationResult();
            result.setEnterpriseId(request.getEnterpriseId());
            result.setScopeType("Scope2");
            result.setCategory("外购能源");
            result.setSubCategory(energyData.getEnergyType());
            result.setPeriodType("monthly");
            result.setPeriodStart(request.getPeriodStart());
            result.setPeriodEnd(request.getPeriodEnd());
            result.setActivityData(energyData.getMeterReading());
            result.setActivityUnit(energyData.getUnit());
            result.setEmissionFactor(factor.getFactorValue());
            result.setFactorUnit(factor.getUnit());
            result.setCo2Emission(emissionValue);
            result.setCh4Emission(BigDecimal.ZERO);
            result.setN2oEmission(BigDecimal.ZERO);
            result.setTotalCo2e(emissionValue);
            result.setCalculationMethod(request.getCalculationMethod() != null ? request.getCalculationMethod() : "GHG_Protocol");
            result.setCalculationStatus("calculated");
            result.setCreateBy(createBy);
            resultMapper.insertResult(result);

            // Create detail record
            CarbonCalculationDetail detail = new CarbonCalculationDetail();
            detail.setResultId(result.getResultId());
            detail.setEnergyDataId(energyData.getDataId());
            detail.setFactorId(factor.getFactorId());
            detail.setActivityValue(energyData.getMeterReading());
            detail.setEmissionValue(emissionValue);
            detailMapper.insertDetail(detail);

            // Add to response
            CarbonCalculationResponse.CalculationDetailItem item = new CarbonCalculationResponse.CalculationDetailItem();
            item.setCategory(result.getCategory());
            item.setSubCategory(result.getSubCategory());
            item.setActivityData(result.getActivityData());
            item.setActivityUnit(result.getActivityUnit());
            item.setEmissionFactor(result.getEmissionFactor());
            item.setEmissionValue(emissionValue);
            response.getCalculationDetails().add(item);

            scope2Total = scope2Total.add(emissionValue);
        }

        response.setScope2Total(scope2Total);
    }

    @Override
    public CarbonCalculationResponse.DataQualityScore evaluateDataQuality(Long enterpriseId, Date startTime, Date endTime) {
        CarbonCalculationResponse.DataQualityScore score = new CarbonCalculationResponse.DataQualityScore();

        List<CarbonEnergyData> dataList = energyDataMapper.selectByEnterpriseAndPeriod(enterpriseId, startTime, endTime);

        if (dataList.isEmpty()) {
            score.setCompleteness(BigDecimal.ZERO);
            score.setAccuracy(BigDecimal.ZERO);
            score.setTimeliness(BigDecimal.ZERO);
            score.setOverallScore(BigDecimal.ZERO);
            return score;
        }

        // Completeness: valid data points / expected data points
        long validCount = dataList.stream().filter(d -> d.getMeterReading() != null && d.getMeterReading().compareTo(BigDecimal.ZERO) > 0).count();
        BigDecimal completeness = new BigDecimal(validCount)
                .multiply(new BigDecimal("100"))
                .divide(new BigDecimal(dataList.size()), 2, RoundingMode.HALF_UP);

        // Accuracy: measured data ratio (dataQuality=1)
        long measuredCount = dataList.stream().filter(d -> "1".equals(d.getDataQuality())).count();
        BigDecimal accuracy = new BigDecimal(measuredCount)
                .multiply(new BigDecimal("100"))
                .divide(new BigDecimal(dataList.size()), 2, RoundingMode.HALF_UP);

        // Timeliness: data submitted on time (simplified: assume all on time for now)
        BigDecimal timeliness = new BigDecimal("100.00");

        // Overall = completeness * 0.4 + accuracy * 0.4 + timeliness * 0.2
        BigDecimal overall = completeness.multiply(new BigDecimal("0.4"))
                .add(accuracy.multiply(new BigDecimal("0.4")))
                .add(timeliness.multiply(new BigDecimal("0.2")));

        score.setCompleteness(completeness);
        score.setAccuracy(accuracy);
        score.setTimeliness(timeliness);
        score.setOverallScore(overall.setScale(2, RoundingMode.HALF_UP));

        return score;
    }

    @Override
    public List<CarbonCalculationResponse.AnomalyData> detectAnomalies(Long enterpriseId, Date startTime, Date endTime) {
        List<CarbonCalculationResponse.AnomalyData> anomalies = new ArrayList<>();
        List<CarbonEnergyData> dataList = energyDataMapper.selectByEnterpriseAndPeriod(enterpriseId, startTime, endTime);

        for (CarbonEnergyData data : dataList) {
            // Negative value detection
            if (data.getMeterReading() != null && data.getMeterReading().compareTo(BigDecimal.ZERO) < 0) {
                CarbonCalculationResponse.AnomalyData anomaly = new CarbonCalculationResponse.AnomalyData();
                anomaly.setEnergyDataId(data.getDataId());
                anomaly.setAnomalyType("negative_value");
                anomaly.setDescription("活动数据为负值: " + data.getMeterReading() + " " + data.getUnit());
                anomaly.setOriginalValue(data.getMeterReading());
                anomaly.setExpectedRange(">= 0");
                anomalies.add(anomaly);
            }

            // Zero value detection
            if (data.getMeterReading() != null && data.getMeterReading().compareTo(BigDecimal.ZERO) == 0) {
                CarbonCalculationResponse.AnomalyData anomaly = new CarbonCalculationResponse.AnomalyData();
                anomaly.setEnergyDataId(data.getDataId());
                anomaly.setAnomalyType("zero_value");
                anomaly.setDescription("活动数据为零值，请确认是否停产或漏报");
                anomaly.setOriginalValue(BigDecimal.ZERO);
                anomaly.setExpectedRange("> 0");
                anomalies.add(anomaly);
            }
        }

        // IQR outlier detection per energy type
        Map<String, List<BigDecimal>> valuesByType = new HashMap<>();
        for (CarbonEnergyData data : dataList) {
            if (data.getMeterReading() != null && data.getMeterReading().compareTo(BigDecimal.ZERO) > 0) {
                valuesByType.computeIfAbsent(data.getEnergyType(), k -> new ArrayList<>()).add(data.getMeterReading());
            }
        }

        for (Map.Entry<String, List<BigDecimal>> entry : valuesByType.entrySet()) {
            List<BigDecimal> values = entry.getValue();
            if (values.size() < 4) continue; // Need at least 4 points for IQR

            Collections.sort(values);
            int q1Idx = values.size() / 4;
            int q3Idx = values.size() * 3 / 4;
            BigDecimal q1 = values.get(q1Idx);
            BigDecimal q3 = values.get(q3Idx);
            BigDecimal iqr = q3.subtract(q1);
            BigDecimal lowerBound = q1.subtract(iqr.multiply(new BigDecimal("1.5")));
            BigDecimal upperBound = q3.add(iqr.multiply(new BigDecimal("1.5")));

            for (CarbonEnergyData data : dataList) {
                if (data.getEnergyType().equals(entry.getKey())
                        && data.getMeterReading() != null
                        && (data.getMeterReading().compareTo(lowerBound) < 0 || data.getMeterReading().compareTo(upperBound) > 0)) {
                    CarbonCalculationResponse.AnomalyData anomaly = new CarbonCalculationResponse.AnomalyData();
                    anomaly.setEnergyDataId(data.getDataId());
                    anomaly.setAnomalyType("iqr_outlier");
                    anomaly.setDescription(entry.getKey() + " 数据超出 IQR 范围: " + data.getMeterReading());
                    anomaly.setOriginalValue(data.getMeterReading());
                    anomaly.setExpectedRange("[" + lowerBound + ", " + upperBound + "]");
                    anomalies.add(anomaly);
                }
            }
        }

        return anomalies;
    }

    /**
     * Get Scope1 category by energy type
     */
    private String getScope1Category(String energyType) {
        switch (energyType) {
            case "煤炭":
            case "天然气":
            case "燃料油":
            case "生物质":
                return "固定燃烧";
            case "柴油":
            case "汽油":
                return "移动燃烧";
            default:
                return "其他直接排放";
        }
    }
}
