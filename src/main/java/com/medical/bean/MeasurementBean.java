package com.medical.bean;

import com.medical.entity.Measurement;
import com.medical.entity.Patient;
import com.medical.service.MeasurementService;
import com.medical.service.PatientService;
import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.List;

@Named("measurementBean")
@RequestScoped  // Fresh bean per request - form data does not need to persist
public class MeasurementBean implements Serializable {

    @Inject
    private MeasurementService measurementService;

    @Inject
    private PatientService patientService;

    // Bound to form fields via #{measurementBean.measurement.temperature}
    private Measurement measurement = new Measurement();

    // The selected patient ID from the dropdown
    private int selectedPatientId;

    public Measurement getMeasurement()                  { return measurement; }
    public void        setMeasurement(Measurement m)     { this.measurement = m; }

    public int  getSelectedPatientId()       { return selectedPatientId; }
    public void setSelectedPatientId(int id) { this.selectedPatientId = id; }

    // Populates the patient dropdown in the form
    public List<Patient> getAvailablePatients() {
        try {
            return patientService.getAllPatients();
        } catch (Exception e) {
            return null;
        }
    }

    // Returns measurements for a specific patient (used in history page)
    public List<Measurement> getMeasurementsForPatient(int patientId) {
        try {
            return measurementService.getMeasurementsForPatient(patientId);
        } catch (Exception e) {
            return null;
        }
    }

    // Returns all measurements (used in measurement list page)
    public List<Measurement> getAllMeasurements() {
        try {
            return measurementService.getAllMeasurements();
        } catch (Exception e) {
            return null;
        }
    }

    // User clicks "Save" on the measurement form
    public String recordMeasurement() {
        try {
            measurement.setPatientId(selectedPatientId);
            measurementService.recordMeasurement(measurement);
            measurement = new Measurement();
            FacesContext.getCurrentInstance()
                .addMessage(null, new FacesMessage(
                    FacesMessage.SEVERITY_INFO, "Mesure enregistree avec succes", null));
            return "measurementList?faces-redirect=true";
        } catch (Exception e) {
            FacesContext.getCurrentInstance()
                .addMessage(null, new FacesMessage(
                    FacesMessage.SEVERITY_ERROR, e.getMessage(), null));
            return null;
        }
    }
}
