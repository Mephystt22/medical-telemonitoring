package com.medical.service;

import com.medical.dao.DoctorDAO;
import com.medical.entity.Doctor;

import java.sql.SQLException;
import java.util.List;

import java.io.Serializable;
public class DoctorService implements Serializable {

    private DoctorDAO doctorDAO = new DoctorDAO();

    public void registerDoctor(Doctor doctor) throws Exception {
        if (doctor.getFirstName() == null || doctor.getFirstName().trim().isEmpty()) {
            throw new Exception("Le prenom est obligatoire");
        }
        if (doctor.getLastName() == null || doctor.getLastName().trim().isEmpty()) {
            throw new Exception("Le nom est obligatoire");
        }
        if (doctor.getEmail() == null || !doctor.getEmail().contains("@")) {
            throw new Exception("Email invalide");
        }

        doctorDAO.add(doctor);
    }

    public void updateDoctor(Doctor doctor) throws Exception {
        if (doctor.getId() <= 0) {
            throw new Exception("ID medecin invalide");
        }

        doctorDAO.update(doctor);
    }

    public void deleteDoctor(int id) throws SQLException {
        doctorDAO.delete(id);
    }

    public Doctor getDoctor(int id) throws SQLException {
        return doctorDAO.getById(id);
    }

    public List<Doctor> getAllDoctors() throws SQLException {
        return doctorDAO.getAll();
    }
}
