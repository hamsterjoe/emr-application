package com.emr.dataClass;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class DiagnosisData {

    private StringProperty diagnosisDate;
    private StringProperty details;
    private StringProperty diagnosisName;
    private StringProperty symptoms;

    // Constructor
    public DiagnosisData(String diagnosisDate, String details, String diagnosisName, String symptoms) {
        this.diagnosisDate = new SimpleStringProperty(diagnosisDate);
        this.details = new SimpleStringProperty(details);
        this.diagnosisName = new SimpleStringProperty(diagnosisName);
        this.symptoms = new SimpleStringProperty(symptoms);
    }

    // Getters and Setters
    public String getDiagnosisDate() {
        return diagnosisDate.get();
    }

    public void setDiagnosisDate(String diagnosisDate) {
        this.diagnosisDate.set(diagnosisDate);
    }

    public StringProperty diagnosisDateProperty() {
        return diagnosisDate;
    }

    public String getDetails() {
        return details.get();
    }

    public void setDetails(String details) {
        this.details.set(details);
    }

    public StringProperty detailsProperty() {
        return details;
    }

    public String getDiagnosisName() {
        return diagnosisName.get();
    }

    public void setDiagnosisName(String diagnosisName) {
        this.diagnosisName.set(diagnosisName);
    }

    public StringProperty diagnosisNameProperty() {
        return diagnosisName;
    }

    public String getSymptoms() {
        return symptoms.get();
    }

    public void setSymptoms(String symptoms) {
        this.symptoms.set(symptoms);
    }

    public StringProperty symptomsProperty() {
        return symptoms;
    }

    // Method to get the data in a single line
    public String getDataString() {
        return String.format("%s;%s;%s;%s", getDiagnosisDate(), getDetails(), getDiagnosisName(), getSymptoms());
    }
}