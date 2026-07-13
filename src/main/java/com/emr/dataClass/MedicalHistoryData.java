package com.emr.dataClass;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class MedicalHistoryData {
    private StringProperty date;
    private StringProperty time;
    private StringProperty ward;
    private StringProperty expert;
    private StringProperty majorComplications;
    private StringProperty observation;
    private StringProperty treatmentResults;

    // Constructor
    public MedicalHistoryData(String date, String time, String ward, String expert,
                              String majorComplications, String observation, String treatmentResults) {
        this.date = new SimpleStringProperty(date);
        this.time = new SimpleStringProperty(time);
        this.ward = new SimpleStringProperty(ward);
        this.expert = new SimpleStringProperty(expert);
        this.majorComplications = new SimpleStringProperty(majorComplications);
        this.observation = new SimpleStringProperty(observation);
        this.treatmentResults = new SimpleStringProperty(treatmentResults);
    }

    // Getters and Setters
    public String getDate() {
        return date.get();
    }

    public void setDate(String date) {
        this.date.set(date);
    }

    public StringProperty dateProperty() {
        return date;
    }

    public String getTime() {
        return time.get();
    }

    public void setTime(String time) {
        this.time.set(time);
    }

    public StringProperty timeProperty() {
        return time;
    }

    public String getWard() {
        return ward.get();
    }

    public void setWard(String ward) {
        this.ward.set(ward);
    }

    public StringProperty wardProperty() {
        return ward;
    }

    public String getExpert() {
        return expert.get();
    }

    public void setExpert(String expert) {
        this.expert.set(expert);
    }

    public StringProperty expertProperty() {
        return expert;
    }

    public String getMajorComplications() {
        return majorComplications.get();
    }

    public void setMajorComplications(String majorComplications) {
        this.majorComplications.set(majorComplications);
    }

    public StringProperty majorComplicationsProperty() {
        return majorComplications;
    }

    public String getObservation() {
        return observation.get();
    }

    public void setObservation(String observation) {
        this.observation.set(observation);
    }

    public StringProperty observationProperty() {
        return observation;
    }

    public String getTreatmentResults() {
        return treatmentResults.get();
    }

    public void setTreatmentResults(String treatmentResults) {
        this.treatmentResults.set(treatmentResults);
    }

    public StringProperty treatmentResultsProperty() {
        return treatmentResults;
    }

    // Method to get the data in a single line
    public String getMedicalHistoryData() {
        return String.format("%s;%s;%s;%s;%s;%s;%s",
                getDate(), getTime(), getWard(), getExpert(), getMajorComplications(),
                getObservation(), getTreatmentResults());
    }
}
