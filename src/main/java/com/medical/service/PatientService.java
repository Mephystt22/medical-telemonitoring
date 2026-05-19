package com.medical.service;

import com.medical.dao.PatientDAO;
import com.medical.entity.Patient;

import java.sql.SQLException;
import java.util.List;

import java.io.Serializable;
public class PatientService implements Serializable {

    private PatientDAO patientDAO = new PatientDAO();

    public void registerPatient(Patient patient) throws Exception {
        // Validation - check required fields
        if (patient.getFirstName() == null || patient.getFirstName().trim().isEmpty()) {
            throw new Exception("Le prenom est obligatoire");
        }
        if (patient.getLastName() == null || patient.getLastName().trim().isEmpty()) {
            throw new Exception("Le nom est obligatoire");
        }
        if (patient.getEmail() == null || !patient.getEmail().contains("@")) {
            throw new Exception("Email invalide");
        }

        patientDAO.add(patient);
    }

    public void updatePatient(Patient patient) throws Exception {
        if (patient.getId() <= 0) {
            throw new Exception("ID patient invalide");
        }
        if (patient.getFirstName() == null || patient.getFirstName().trim().isEmpty()) {
            throw new Exception("Le prenom est obligatoire");
        }
        if (patient.getLastName() == null || patient.getLastName().trim().isEmpty()) {
            throw new Exception("Le nom est obligatoire");
        }

        patientDAO.update(patient);
    }

    public void deletePatient(int id) throws SQLException {
        patientDAO.delete(id);
    }

    public Patient getPatient(int id) throws SQLException {
        return patientDAO.getById(id);
    }

    public List<Patient> getAllPatients() throws SQLException {
        return patientDAO.getAll();
    }
}
