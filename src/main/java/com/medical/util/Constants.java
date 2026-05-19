package com.medical.util;

public class Constants {

    // Temperature thresholds (Celsius)
    public static final double TEMP_LOW_WARN      = 36.0;
    public static final double TEMP_NORMAL_MIN    = 36.5;
    public static final double TEMP_NORMAL_MAX    = 37.5;
    public static final double TEMP_HIGH_WARN     = 38.0;
    public static final double TEMP_HIGH_CRITICAL = 39.0;

    // Heart rate thresholds (bpm)
    public static final int HR_CRITICAL_LOW  = 50;
    public static final int HR_NORMAL_MIN    = 60;
    public static final int HR_NORMAL_MAX    = 100;
    public static final int HR_HIGH_WARN     = 110;
    public static final int HR_CRITICAL_HIGH = 130;

    // Oxygen saturation thresholds (%)
    public static final double O2_CRITICAL = 90.0;
    public static final double O2_WARNING  = 94.0;
    public static final double O2_NORMAL   = 95.0;

    // Alert severity levels
    public static final String SEVERITY_LOW    = "LOW";
    public static final String SEVERITY_MEDIUM = "MEDIUM";
    public static final String SEVERITY_HIGH   = "HIGH";

    // Alert status values
    public static final String STATUS_NEW          = "NEW";
    public static final String STATUS_ACKNOWLEDGED = "ACKNOWLEDGED";
    public static final String STATUS_RESOLVED     = "RESOLVED";

    // Alert type identifiers
    public static final String ALERT_TEMPERATURE     = "TEMPERATURE";
    public static final String ALERT_HEART_RATE      = "HEART_RATE";
    public static final String ALERT_OXYGEN          = "OXYGEN_SATURATION";
    public static final String ALERT_BLOOD_PRESSURE  = "BLOOD_PRESSURE";
}
