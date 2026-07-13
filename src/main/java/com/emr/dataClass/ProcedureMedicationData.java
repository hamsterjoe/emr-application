package com.emr.dataClass;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class ProcedureMedicationData {

    private StringProperty PM_Amount;
    private StringProperty PM_Date;
    private StringProperty PM_Frequency;
    private StringProperty PM_Precaution;
    private StringProperty PM_ProcedureType;
    private StringProperty PM_StaffSignature;

    // Constructor
    public ProcedureMedicationData(String pm_Amount, String pm_Date, String pm_Frequency,
                                   String pm_Precaution, String pm_ProcedureType, String pm_StaffSignature) {
        this.PM_Amount = new SimpleStringProperty(pm_Amount);
        this.PM_Date = new SimpleStringProperty(pm_Date);
        this.PM_Frequency = new SimpleStringProperty(pm_Frequency);
        this.PM_Precaution = new SimpleStringProperty(pm_Precaution);
        this.PM_ProcedureType = new SimpleStringProperty(pm_ProcedureType);
        this.PM_StaffSignature = new SimpleStringProperty(pm_StaffSignature);
    }

    // Getters and Setters
    public String getPM_Amount() {
        return PM_Amount.get();
    }

    public void setPM_Amount(String pm_Amount) {
        this.PM_Amount.set(pm_Amount);
    }

    public StringProperty PM_AmountProperty() {
        return PM_Amount;
    }

    public String getPM_Date() {
        return PM_Date.get();
    }

    public void setPM_Date(String pm_Date) {
        this.PM_Date.set(pm_Date);
    }

    public StringProperty PM_DateProperty() {
        return PM_Date;
    }

    public String getPM_Frequency() {
        return PM_Frequency.get();
    }

    public void setPM_Frequency(String pm_Frequency) {
        this.PM_Frequency.set(pm_Frequency);
    }

    public StringProperty PM_FrequencyProperty() {
        return PM_Frequency;
    }

    public String getPM_Precaution() {
        return PM_Precaution.get();
    }

    public void setPM_Precaution(String pm_Precaution) {
        this.PM_Precaution.set(pm_Precaution);
    }

    public StringProperty PM_PrecautionProperty() {
        return PM_Precaution;
    }

    public String getPM_ProcedureType() {
        return PM_ProcedureType.get();
    }

    public void setPM_ProcedureType(String pm_ProcedureType) {
        this.PM_ProcedureType.set(pm_ProcedureType);
    }

    public StringProperty PM_ProcedureTypeProperty() {
        return PM_ProcedureType;
    }

    public String getPM_StaffSignature() {
        return PM_StaffSignature.get();
    }

    public void setPM_StaffSignature(String pm_StaffSignature) {
        this.PM_StaffSignature.set(pm_StaffSignature);
    }

    public StringProperty PM_StaffSignatureProperty() {
        return PM_StaffSignature;
    }

    // Method to get the data in a single line
    public String getAllProcedureMedicationData() {
        String delimiter = ";";
        StringBuilder allProcedureMedicationData = new StringBuilder();

        allProcedureMedicationData.append(PM_Amount.get()).append(delimiter);
        allProcedureMedicationData.append(PM_Date.get()).append(delimiter);
        allProcedureMedicationData.append(PM_Frequency.get()).append(delimiter);
        allProcedureMedicationData.append(PM_Precaution.get()).append(delimiter);
        allProcedureMedicationData.append(PM_ProcedureType.get()).append(delimiter);
        allProcedureMedicationData.append(PM_StaffSignature.get());

        return allProcedureMedicationData.toString();
    }
}
