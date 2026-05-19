package com.medical.entity;

import java.time.LocalDateTime;

public class Measurement {

    private int           id;
    private int           patientId;
    private Double        temperature;       // Wrapper type - can be null
    private Integer       heartRate;         // Wrapper type - can be null
    private String        bloodPressure;
    private Double        bloodGlucose;
    private Double        oxygenSaturation;
    private LocalDateTime measuredAt;
    private String        notes;

    public Measurement() {}

    // Getters
    public int           getId()               { return id; }
    public int           getPatientId()        { return patientId; }
    public Double        getTemperature()      { return temperature; }
    public Integer       getHeartRate()        { return heartRate; }
    public String        getBloodPressure()    { return bloodPressure; }
    public Double        getBloodGlucose()     { return bloodGlucose; }
    public Double        getOxygenSaturation() { return oxygenSaturation; }
    public LocalDateTime getMeasuredAt()       { return measuredAt; }
    public String        getNotes()            { return notes; }

    // Setters
    public void setId(int id)                          { this.id = id; }
    public void setPatientId(int patientId)            { this.patientId = patientId; }
    public void setTemperature(Double temperature)     { this.temperature = temperature; }
    public void setHeartRate(Integer heartRate)        { this.heartRate = heartRate; }
    public void setBloodPressure(String bp)            { this.bloodPressure = bp; }
    public void setBloodGlucose(Double bg)             { this.bloodGlucose = bg; }
    public void setOxygenSaturation(Double os)         { this.oxygenSaturation = os; }
    public void setMeasuredAt(LocalDateTime measuredAt){ this.measuredAt = measuredAt; }
    public void setNotes(String notes)                 { this.notes = notes; }
}
