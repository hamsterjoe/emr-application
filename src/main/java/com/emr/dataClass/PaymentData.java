package com.emr.dataClass;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class PaymentData {
    
    private StringProperty PY_Amount;
    private StringProperty PY_Date;
    private StringProperty PY_ID;
    private StringProperty PY_Method;
    private StringProperty PY_TreatmentType;
    private StringProperty P_ID;

    // Constructor
    public PaymentData(String py_Amount, String py_Date, String py_ID,
                       String py_Method, String py_TreatmentType, String p_ID) {
        this.PY_Amount = new SimpleStringProperty(py_Amount);
        this.PY_Date = new SimpleStringProperty(py_Date);
        this.PY_ID = new SimpleStringProperty(py_ID);
        this.PY_Method = new SimpleStringProperty(py_Method);
        this.PY_TreatmentType = new SimpleStringProperty(py_TreatmentType);
        this.P_ID = new SimpleStringProperty(p_ID);
    }

    // Getters and Setters
    public String getPY_Amount() {
        return PY_Amount.get();
    }

    public void setPY_Amount(String py_Amount) {
        this.PY_Amount.set(py_Amount);
    }

    public StringProperty PY_AmountProperty() {
        return PY_Amount;
    }

    public String getPY_Date() {
        return PY_Date.get();
    }

    public void setPY_Date(String py_Date) {
        this.PY_Date.set(py_Date);
    }

    public StringProperty PY_DateProperty() {
        return PY_Date;
    }

    public String getPY_ID() {
        return PY_ID.get();
    }

    public void setPY_ID(String py_ID) {
        this.PY_ID.set(py_ID);
    }

    public StringProperty PY_IDProperty() {
        return PY_ID;
    }

    public String getPY_Method() {
        return PY_Method.get();
    }

    public void setPY_Method(String py_Method) {
        this.PY_Method.set(py_Method);
    }

    public StringProperty PY_MethodProperty() {
        return PY_Method;
    }

    public String getPY_TreatmentType() {
        return PY_TreatmentType.get();
    }

    public void setPY_TreatmentType(String py_TreatmentType) {
        this.PY_TreatmentType.set(py_TreatmentType);
    }

    public StringProperty PY_TreatmentTypeProperty() {
        return PY_TreatmentType;
    }

    public String getP_ID() {
        return P_ID.get();
    }

    public void setP_ID(String p_ID) {
        this.P_ID.set(p_ID);
    }

    public StringProperty P_IDProperty() {
        return P_ID;
    }

    // Method to get the data in a single line
    public String getDataString() {
        return String.format("%s;%s;%s;%s;%s;%s",
                getPY_Amount(), getPY_Date(), getPY_ID(), getPY_Method(), getPY_TreatmentType(), getP_ID());
    }
}


