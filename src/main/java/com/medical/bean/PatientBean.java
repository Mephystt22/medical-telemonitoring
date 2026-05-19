package com.medical.bean;

import com.medical.entity.Patient;
import com.medical.service.PatientService;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.List;

@Named("patientBean")   // JSF EL name: #{patientBean}
@SessionScoped          // Lives for the user's entire session
public class PatientBean implements Serializable {

    @Inject
    private PatientService patientService;

    // Bound to the add/edit form fields via #{patientBean.patientForm.firstName}
    private Patient patientForm = new Patient();

    // Holds the patient selected for view or edit
    private Patient selectedPatient;

    // --- GETTERS AND SETTERS (required by JSF) ---

    public Patient getPatientForm()                    { return patientForm; }
    public void    setPatientForm(Patient patientForm) { this.patientForm = patientForm; }

    public Patient getSelectedPatient()                        { return selectedPatient; }
    public void    setSelectedPatient(Patient selectedPatient) { this.selectedPatient = selectedPatient; }

    // Called by patientList.xhtml to populate the data table
    public List<Patient> getPatients() {
        try {
            return patientService.getAllPatients();
        } catch (Exception e) {
            addError("Impossible de charger la liste des patients: " + e.getMessage());
            return null;
        }
    }

    // --- ACTION METHODS (called by h:commandButton) ---

    // User clicks "Save" on the Add Patient form
    public String createPatient() {
        try {
            patientService.registerPatient(patientForm);
            patientForm = new Patient(); // Reset form for next use
            addInfo("Patient enregistre avec succes");
            return "patientList?faces-redirect=true"; // Navigate to list
        } catch (Exception e) {
            addError(e.getMessage());
            return null; // Stay on same page
        }
    }

    // User clicks "Edit" button on a row
    public String selectForEdit(int id) {
        try {
            selectedPatient = patientService.getPatient(id);
            patientForm = selectedPatient;
            return "patientEdit?faces-redirect=true";
        } catch (Exception e) {
            addError("Patient introuvable");
            return null;
        }
    }

    // User submits the Edit form
    public String updatePatient() {
        try {
            patientService.updatePatient(patientForm);
            patientForm = new Patient();
            addInfo("Patient mis a jour");
            return "patientList?faces-redirect=true";
        } catch (Exception e) {
            addError(e.getMessage());
            return null;
        }
    }

    // User clicks "Delete" on a row
    public String deletePatient(int id) {
        try {
            patientService.deletePatient(id);
            addInfo("Patient supprime");
            return "patientList?faces-redirect=true";
        } catch (Exception e) {
            addError("Erreur lors de la suppression");
            return null;
        }
    }

    // User clicks "Details" on a row
    public String viewDetails(int id) {
        try {
            selectedPatient = patientService.getPatient(id);
            return "patientDetails?faces-redirect=true";
        } catch (Exception e) {
            addError("Patient introuvable");
            return null;
        }
    }

    // --- HELPER METHODS ---

    private void addInfo(String message) {
        FacesContext.getCurrentInstance()
            .addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, message, null));
    }

    private void addError(String message) {
        FacesContext.getCurrentInstance()
            .addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, message, null));
    }
}
