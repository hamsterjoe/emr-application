package com.emr.dataClass;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class TreatmentData {
    
    
    private StringProperty T_AssignedDoctor;
    private StringProperty T_Cost;
    private StringProperty T_EndDate;
    private StringProperty T_Equipment;
    private StringProperty T_Illness;
    private StringProperty T_StartDate;

    public TreatmentData(String T_AssignedDoctor, String T_Cost, String T_EndDate, String T_Equipment, String T_Illness, String T_StartDate) {
    this.T_AssignedDoctor = new SimpleStringProperty(T_AssignedDoctor);
    this.T_Cost = new SimpleStringProperty(T_Cost);
    this.T_EndDate = new SimpleStringProperty(T_EndDate);
    this.T_Equipment = new SimpleStringProperty(T_Equipment);
    this.T_Illness = new SimpleStringProperty(T_Illness);
    this.T_StartDate = new SimpleStringProperty(T_StartDate);
    }

    // Getters and Setters
    public String getT_AssignedDoctor() {
        return T_AssignedDoctor.get();
    }

    public void setT_AssignedDoctor(String T_AssignedDoctor) {
        this.T_AssignedDoctor.set(T_AssignedDoctor);
    }

    public StringProperty T_AssignedDoctorProperty() {
        return T_AssignedDoctor;
    }

    public String getT_Cost() {
        return T_Cost.get();
    }

    public void setT_Cost(String T_Cost) {
        this.T_Cost.set(T_Cost);
    }

    public StringProperty T_CostProperty() {
        return T_Cost;
    }

    public String getT_EndDate() {
        return T_EndDate.get();
    }

    public void setT_EndDate(String T_EndDate) {
        this.T_EndDate.set(T_EndDate);
    }

    public StringProperty T_EndDateProperty() {
        return T_EndDate;
    }

    public String getT_Equipment() {
        return T_Equipment.get();
    }

    public void setT_Equipment(String T_Equipment) {
        this.T_Equipment.set(T_Equipment);
    }

    public StringProperty T_EquipmentProperty() {
        return T_Equipment;
    }

    public String getT_Illness() {
        return T_Illness.get();
    }

    public void setT_Illness(String T_Illness) {
        this.T_Illness.set(T_Illness);
    }

    public StringProperty T_IllnessProperty() {
        return T_Illness;
    }

    public String getT_StartDate() {
        return T_StartDate.get();
    }

    public void setT_StartDate(String T_StartDate) {
        this.T_StartDate.set(T_StartDate);
    }

    public StringProperty T_StartDateProperty() {
        return T_StartDate;
    }

    // Method to get the data in a single line
    public String getDataString() {
        return String.format("%s;%s;%s;%s;%s;%s", getT_AssignedDoctor(), getT_Cost(), getT_EndDate(), getT_Equipment(), getT_Illness(), getT_StartDate());
    } 
}