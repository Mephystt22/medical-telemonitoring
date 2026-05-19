package com.medical.entity;

import java.time.LocalDateTime;

public class Alert {

    private int           id;
    private int           patientId;
    private Integer       measurementId;   // nullable
    private String        alertType;
    private String        severity;        // LOW, MEDIUM, HIGH
    private String        message;
    private String        status;          // NEW, ACKNOWLEDGED, RESOLVED
    private LocalDateTime createdAt;

    public Alert() {}

    // Getters
    public int           getId()            { return id; }
    public int           getPatientId()     { return patientId; }
    public Integer       getMeasurementId() { return measurementId; }
    public String        getAlertType()     { return alertType; }
    public String        getSeverity()      { return severity; }
    public String        getMessage()       { return message; }
    public String        getStatus()        { return status; }
    public LocalDateTime getCreatedAt()     { return createdAt; }

    // Setters
    public void setId(int id)                          { this.id = id; }
    public void setPatientId(int patientId)            { this.patientId = patientId; }
    public void setMeasurementId(Integer mid)          { this.measurementId = mid; }
    public void setAlertType(String alertType)         { this.alertType = alertType; }
    public void setSeverity(String severity)           { this.severity = severity; }
    public void setMessage(String message)             { this.message = message; }
    public void setStatus(String status)               { this.status = status; }
    public void setCreatedAt(LocalDateTime createdAt)  { this.createdAt = createdAt; }

    // Convenience methods used in XHTML rendered= attributes
    public boolean isNew()          { return "NEW".equals(status); }
    public boolean isHighSeverity() { return "HIGH".equals(severity); }
}
