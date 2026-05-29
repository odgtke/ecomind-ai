package com.ecomind.carbon.util;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.Map;

/**
 * 碳核算单位换算工具类
 */
public class CarbonUnitConverter {

    /**
     * Energy unit conversion factors to standard unit
     */
    private static final Map<String, BigDecimal> ENERGY_CONVERSION = new HashMap<>();
    static {
        // To kWh
        ENERGY_CONVERSION.put("kWh", new BigDecimal("1"));
        ENERGY_CONVERSION.put("MWh", new BigDecimal("1000"));
        ENERGY_CONVERSION.put("GJ", new BigDecimal("277.7778"));
        ENERGY_CONVERSION.put("MJ", new BigDecimal("0.2777778"));

        // To cubic meters
        ENERGY_CONVERSION.put("m³", new BigDecimal("1"));
        ENERGY_CONVERSION.put("万m³", new BigDecimal("10000"));

        // To liters
        ENERGY_CONVERSION.put("L", new BigDecimal("1"));
        ENERGY_CONVERSION.put("mL", new BigDecimal("0.001"));

        // To tonnes
        ENERGY_CONVERSION.put("t", new BigDecimal("1"));
        ENERGY_CONVERSION.put("kg", new BigDecimal("0.001"));
        ENERGY_CONVERSION.put("g", new BigDecimal("0.000001"));
    }

    /**
     * Convert value from source unit to target unit
     *
     * @param value     the value to convert
     * @param fromUnit  source unit
     * @param toUnit    target unit
     * @return converted value
     */
    public static BigDecimal convert(BigDecimal value, String fromUnit, String toUnit) {
        if (value == null) {
            return BigDecimal.ZERO;
        }

        BigDecimal fromFactor = ENERGY_CONVERSION.getOrDefault(fromUnit, BigDecimal.ONE);
        BigDecimal toFactor = ENERGY_CONVERSION.getOrDefault(toUnit, BigDecimal.ONE);

        // Convert to base unit first, then to target unit
        return value.multiply(fromFactor).divide(toFactor, 8, RoundingMode.HALF_UP);
    }

    /**
     * Convert CO2e from kg to tonnes
     */
    public static BigDecimal kgToTonnes(BigDecimal kgValue) {
        if (kgValue == null) {
            return BigDecimal.ZERO;
        }
        return kgValue.divide(new BigDecimal("1000"), 4, RoundingMode.HALF_UP);
    }

    /**
     * Convert CO2e from tonnes to kg
     */
    public static BigDecimal tonnesToKg(BigDecimal tonneValue) {
        if (tonneValue == null) {
            return BigDecimal.ZERO;
        }
        return tonneValue.multiply(new BigDecimal("1000"));
    }
}
