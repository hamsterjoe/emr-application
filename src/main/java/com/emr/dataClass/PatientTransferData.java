package com.emr.dataClass;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class PatientTransferData {
    
    private StringProperty PT_Date;
    private StringProperty PT_FromDate;
    private StringProperty PT_FromHospital;
    private StringProperty PT_ToDate;
    private StringProperty PT_ToHospital;
    private StringProperty P_ID;

    // Constructor
    public PatientTransferData(String pt_Date, String pt_FromDate, String pt_FromHospital,
                               String pt_ToDate, String pt_ToHospital, String p_ID) {
        this.PT_Date = new SimpleStringProperty(pt_Date);
        this.PT_FromDate = new SimpleStringProperty(pt_FromDate);
        this.PT_FromHospital = new SimpleStringProperty(pt_FromHospital);
        this.PT_ToDate = new SimpleStringProperty(pt_ToDate);
        this.PT_ToHospital = new SimpleStringProperty(pt_ToHospital);
        this.P_ID = new SimpleStringProperty(p_ID);
    }

    // Getters and Setters
    public StringProperty pt_DateProperty(){
        return PT_Date;
    }
    
    public StringProperty pt_FromDateProperty(){
        return PT_FromDate;
    }
    
    public StringProperty pt_FromHospitalProperty(){
        return PT_FromHospital;
    }
    
    public StringProperty pt_ToDateProperty(){
        return PT_ToDate;
    }
    
    public StringProperty pt_ToHospitalProperty(){
        return PT_ToHospital;
    }
    
    public StringProperty p_IDProperty(){
        return P_ID;
    }
    
    public String getTransferData() {
        return PT_Date + ";" + PT_FromDate + ";" + PT_FromHospital + ";" + PT_ToDate + ";" +
                PT_ToHospital + ";" + P_ID;
    }

    // Getters and Setters
    public String getPT_Date() {
        return PT_Date.get();
    }

    public String getPT_FromDate() {
        return PT_FromDate.get();
    }

    public String getPT_FromHospital() {
        return PT_FromHospital.get();
    }

    public String getPT_ToDate() {
        return PT_ToDate.get();
    }

    public String getPT_ToHospital() {
        return PT_ToHospital.get();
    }

    public String getP_ID() {
        return P_ID.get();
    }
    
    public void setPt_FromDate(String ptFromDate){
        this.PT_FromDate.set(ptFromDate);
    }
    
    public void setPt_FromHospital(String ptFromHospital){
        this.PT_FromHospital.set(ptFromHospital);
    }
    
     public void setPt_ToDate(String ptToDate){
        this.PT_ToDate.set(ptToDate);
    }
     
    public void setPt_Date(String ptDate){
        this.PT_Date.set(ptDate);
    }
    
    public void setP_ID(String pID){
        this.P_ID.set(pID);
    }
    
    public void setPt_ToHospital(String ptToHospital){
        this.PT_ToHospital.set(ptToHospital);
    }

    // Method to get the data in a single line
    public String getPTDataString(){
        return String.format("%s;%s;%s;%s;%s;%s;", getPT_Date(),getPT_ToDate(),getPT_FromDate(),getPT_ToHospital(),getPT_FromHospital(),getP_ID());
    }

}
