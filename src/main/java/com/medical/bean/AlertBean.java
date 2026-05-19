package com.medical.bean;

import com.medical.entity.Alert;
import com.medical.service.AlertService;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.List;

@Named("alertBean")
@SessionScoped
public class AlertBean implements Serializable {

    @Inject
    private AlertService alertService;

    public List<Alert> getAllAlerts() {
        try {
            return alertService.getAllAlerts();
        } catch (Exception e) {
            addError("Impossible de charger les alertes");
            return null;
        }
    }

    public String acknowledge(int alertId) {
        try {
            alertService.acknowledge(alertId);
            addInfo("Alerte prise en charge");
            return "alertList?faces-redirect=true";
        } catch (Exception e) {
            addError("Erreur: " + e.getMessage());
            return null;
        }
    }

    public String resolve(int alertId) {
        try {
            alertService.resolve(alertId);
            addInfo("Alerte resolue");
            return "alertList?faces-redirect=true";
        } catch (Exception e) {
            addError("Erreur: " + e.getMessage());
            return null;
        }
    }

    private void addInfo(String msg) {
        FacesContext.getCurrentInstance()
            .addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, msg, null));
    }

    private void addError(String msg) {
        FacesContext.getCurrentInstance()
            .addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, msg, null));
    }
}
