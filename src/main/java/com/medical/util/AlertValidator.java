package com.medical.util;

import com.medical.entity.Alert;
import com.medical.entity.Measurement;

import java.util.ArrayList;
import java.util.List;

public class AlertValidator {

    // Check a measurement against all thresholds
    // Returns list of Alert objects to be saved - empty if all normal
    public List<Alert> check(Measurement m) {
        List<Alert> alerts = new ArrayList<>();

        if (m.getTemperature() != null) {
            Alert a = checkTemperature(m);
            if (a != null) alerts.add(a);
        }

        if (m.getHeartRate() != null) {
            Alert a = checkHeartRate(m);
            if (a != null) alerts.add(a);
        }

        if (m.getOxygenSaturation() != null) {
            Alert a = checkOxygen(m);
            if (a != null) alerts.add(a);
        }

        return alerts;
    }

    private Alert checkTemperature(Measurement m) {
        double temp = m.getTemperature();
        String severity = null;
        String message  = null;

        if (temp >= Constants.TEMP_HIGH_CRITICAL) {
            severity = Constants.SEVERITY_HIGH;
            message  = "Temperature critique: " + temp + " degC (seuil: " + Constants.TEMP_HIGH_CRITICAL + ")";
        } else if (temp >= Constants.TEMP_HIGH_WARN || temp < Constants.TEMP_LOW_WARN) {
            severity = Constants.SEVERITY_MEDIUM;
            message  = "Temperature anormale: " + temp + " degC";
        }

        if (severity == null) return null;

        Alert alert = new Alert();
        alert.setPatientId(m.getPatientId());
        alert.setMeasurementId(m.getId());
        alert.setAlertType(Constants.ALERT_TEMPERATURE);
        alert.setSeverity(severity);
        alert.setMessage(message);
        alert.setStatus(Constants.STATUS_NEW);
        return alert;
    }

    private Alert checkHeartRate(Measurement m) {
        int hr = m.getHeartRate();
        String severity = null;
        String message  = null;

        if (hr >= Constants.HR_CRITICAL_HIGH || hr <= Constants.HR_CRITICAL_LOW) {
            severity = Constants.SEVERITY_HIGH;
            message  = "Frequence cardiaque critique: " + hr + " bpm";
        } else if (hr > Constants.HR_NORMAL_MAX || hr < Constants.HR_NORMAL_MIN) {
            severity = Constants.SEVERITY_MEDIUM;
            message  = "Frequence cardiaque anormale: " + hr + " bpm";
        }

        if (severity == null) return null;

        Alert alert = new Alert();
        alert.setPatientId(m.getPatientId());
        alert.setMeasurementId(m.getId());
        alert.setAlertType(Constants.ALERT_HEART_RATE);
        alert.setSeverity(severity);
        alert.setMessage(message);
        alert.setStatus(Constants.STATUS_NEW);
        return alert;
    }

    private Alert checkOxygen(Measurement m) {
        double o2 = m.getOxygenSaturation();
        String severity = null;
        String message  = null;

        if (o2 < Constants.O2_CRITICAL) {
            severity = Constants.SEVERITY_HIGH;
            message  = "Saturation O2 critique: " + o2 + "% (seuil: " + Constants.O2_CRITICAL + ")";
        } else if (o2 < Constants.O2_WARNING) {
            severity = Constants.SEVERITY_MEDIUM;
            message  = "Saturation O2 basse: " + o2 + "%";
        }

        if (severity == null) return null;

        Alert alert = new Alert();
        alert.setPatientId(m.getPatientId());
        alert.setMeasurementId(m.getId());
        alert.setAlertType(Constants.ALERT_OXYGEN);
        alert.setSeverity(severity);
        alert.setMessage(message);
        alert.setStatus(Constants.STATUS_NEW);
        return alert;
    }
}
