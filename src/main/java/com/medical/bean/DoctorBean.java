package com.medical.bean;

import com.medical.entity.Doctor;
import com.medical.service.DoctorService;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.List;

@Named("doctorBean")
@SessionScoped
public class DoctorBean implements Serializable {

    @Inject
    private DoctorService doctorService;

    private Doctor doctorForm = new Doctor();
    private Doctor selectedDoctor;

    public Doctor getDoctorForm()                    { return doctorForm; }
    public void   setDoctorForm(Doctor doctorForm)   { this.doctorForm = doctorForm; }

    public Doctor getSelectedDoctor()                      { return selectedDoctor; }
    public void   setSelectedDoctor(Doctor selectedDoctor) { this.selectedDoctor = selectedDoctor; }

    public List<Doctor> getDoctors() {
        try {
            return doctorService.getAllDoctors();
        } catch (Exception e) {
            addError("Impossible de charger les medecins");
            return null;
        }
    }

    public String createDoctor() {
        try {
            doctorService.registerDoctor(doctorForm);
            doctorForm = new Doctor();
            addInfo("Medecin enregistre avec succes");
            return "doctorList?faces-redirect=true";
        } catch (Exception e) {
            addError(e.getMessage());
            return null;
        }
    }

    public String selectForEdit(int id) {
        try {
            selectedDoctor = doctorService.getDoctor(id);
            doctorForm = selectedDoctor;
            return "doctorEdit?faces-redirect=true";
        } catch (Exception e) {
            addError("Medecin introuvable");
            return null;
        }
    }

    public String updateDoctor() {
        try {
            doctorService.updateDoctor(doctorForm);
            doctorForm = new Doctor();
            addInfo("Medecin mis a jour");
            return "doctorList?faces-redirect=true";
        } catch (Exception e) {
            addError(e.getMessage());
            return null;
        }
    }

    public String deleteDoctor(int id) {
        try {
            doctorService.deleteDoctor(id);
            addInfo("Medecin supprime");
            return "doctorList?faces-redirect=true";
        } catch (Exception e) {
            addError("Erreur lors de la suppression");
            return null;
        }
    }

    private void addInfo(String message) {
        FacesContext.getCurrentInstance()
            .addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, message, null));
    }

    private void addError(String message) {
        FacesContext.getCurrentInstance()
            .addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, message, null));
    }
}
