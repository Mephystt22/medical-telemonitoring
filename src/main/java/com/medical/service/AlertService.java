package com.medical.service;

import com.medical.dao.AlertDAO;
import com.medical.entity.Alert;
import com.medical.util.Constants;

import java.sql.SQLException;
import java.util.List;

import java.io.Serializable;
public class AlertService implements Serializable {

    private AlertDAO alertDAO = new AlertDAO();

    public List<Alert> getAllAlerts() throws SQLException {
        return alertDAO.getAll();
    }

    public List<Alert> getAlertsForPatient(int patientId) throws SQLException {
        return alertDAO.getByPatient(patientId);
    }

    public void acknowledge(int alertId) throws SQLException {
        alertDAO.updateStatus(alertId, Constants.STATUS_ACKNOWLEDGED);
    }

    public void resolve(int alertId) throws SQLException {
        alertDAO.updateStatus(alertId, Constants.STATUS_RESOLVED);
    }
}
