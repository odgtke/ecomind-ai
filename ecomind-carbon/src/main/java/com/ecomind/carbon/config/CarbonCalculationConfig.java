package com.ecomind.carbon.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

/**
 * 碳核算配置类
 * GWP values from IPCC AR6 (100-year timeframe)
 */
@Component
@ConfigurationProperties(prefix = "ecomind.carbon")
public class CarbonCalculationConfig {

    /**
     * GWP (Global Warming Potential) values
     */
    private Map<String, BigDecimal> gwpValues = new HashMap<>();

    /**
     * Default calculation method
     */
    private String defaultMethod = "GHG_Protocol";

    /**
     * Default factor year
     */
    private Integer defaultFactorYear = 2024;

    /**
     * Default region
     */
    private String defaultRegion = "CN";

    public CarbonCalculationConfig() {
        // IPCC AR6 GWP values
        gwpValues.put("CO2", new BigDecimal("1"));
        gwpValues.put("CH4", new BigDecimal("27.2"));
        gwpValues.put("N2O", new BigDecimal("273"));
    }

    public Map<String, BigDecimal> getGwpValues() {
        return gwpValues;
    }

    public void setGwpValues(Map<String, BigDecimal> gwpValues) {
        this.gwpValues = gwpValues;
    }

    public String getDefaultMethod() {
        return defaultMethod;
    }

    public void setDefaultMethod(String defaultMethod) {
        this.defaultMethod = defaultMethod;
    }

    public Integer getDefaultFactorYear() {
        return defaultFactorYear;
    }

    public void setDefaultFactorYear(Integer defaultFactorYear) {
        this.defaultFactorYear = defaultFactorYear;
    }

    public String getDefaultRegion() {
        return defaultRegion;
    }

    public void setDefaultRegion(String defaultRegion) {
        this.defaultRegion = defaultRegion;
    }
}
