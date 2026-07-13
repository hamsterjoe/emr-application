package com.emr.dataClass;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class AnalysisData {
    
    // Declaration of attributes 
    private StringProperty A_Date; 
    private StringProperty A_Equipment; 
    private StringProperty A_ID; 
    private StringProperty A_Result; 
    private StringProperty A_Type; 
    
    // Constructor
    public AnalysisData(String A_Date, String A_Equipment, String A_ID, String A_Result, String A_Type) {
        this.A_Date = new SimpleStringProperty(A_Date);
        this.A_Equipment = new SimpleStringProperty(A_Equipment);
        this.A_ID = new SimpleStringProperty(A_ID);
        this.A_Result = new SimpleStringProperty(A_Result);
        this.A_Type = new SimpleStringProperty(A_Type);
    }

    // Getters and Setters
    public String getAnalysisDate() {
        return A_Date.get();
    }

    public void setAnalysisDate(String Date) {
        A_Date.set(Date);
    }

    public StringProperty analysisDateProperty() {
        return A_Date;
    }

    public String getAnalysisEquipment() {
        return A_Equipment.get();
    }

    public void setAnalysisEquipment(String equipment) {
        A_Equipment.set(equipment);
    }

    public StringProperty equipmentProperty() {
        return A_Equipment;
    }

    public String getAnalysisID() {
        return A_ID.get();
    }

    public void setAnalysisID(String ID) {
        A_ID.set(ID);
    }

    public StringProperty idProperty() {
        return A_ID;
    }

    public String getAnalysisResult() {
        return A_Result.get();
    }

    public void setAnalysisResult(String result) {
        A_Result.set(result);
    }

    public StringProperty resultProperty() {
        return A_Result;
    }

    public String getAnalysisType() {
        return A_Type.get();
    }

    public void setAnalysisType(String type) {
        A_Type.set(type);
    }

    public StringProperty typeProperty() {
        return A_Type;
    }

    // Method to get the data in a single line
    public String getAnalysisData() {
        return String.format("%s;%s;%s;%s;%s", getAnalysisDate(), getAnalysisEquipment(), getAnalysisID(), getAnalysisResult(), getAnalysisType());
    }
}