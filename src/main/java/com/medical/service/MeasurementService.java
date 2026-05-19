package com.medical.service;

import com.medical.dao.AlertDAO;
import com.medical.dao.MeasurementDAO;
import com.medical.entity.Alert;
import com.medical.entity.Measurement;
import com.medical.util.AlertValidator;

import java.sql.SQLException;
import java.util.List;

import java.io.Serializable;
public class MeasurementService implements Serializable {

    private MeasurementDAO measurementDAO = new MeasurementDAO();
    private AlertDAO        alertDAO      = new AlertDAO();
    private AlertValidator  validator     = new AlertValidator();

    // Save the measurement AND automatically check thresholds
    // If any vital sign is out of range, creates an Alert in the DB
    public void recordMeasurement(Measurement measurement) throws SQLException {
        measurementDAO.add(measurement);

        // Check every value against its threshold
        List<Alert> alerts = validator.check(measurement);

        // Save any triggered alerts
        for (Alert alert : alerts) {
            alertDAO.add(alert);
        }
    }

    public List<Measurement> getMeasurementsForPatient(int patientId) throws SQLException {
        return measurementDAO.getByPatient(patientId);
    }

    public Measurement getLatest(int patientId) throws SQLException {
        return measurementDAO.getLatestByPatient(patientId);
    }

    public List<Measurement> getAllMeasurements() throws SQLException {
        return measurementDAO.getAll();
    }
}
