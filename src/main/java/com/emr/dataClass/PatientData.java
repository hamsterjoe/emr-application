package com.emr.dataClass;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class PatientData {

    private StringProperty address;
    private StringProperty age;
    private StringProperty birthday;
    private StringProperty bloodGroup;
    private StringProperty contact;
    private StringProperty gender;
    private StringProperty id;
    private StringProperty name;

    // Constructor
    public PatientData(String address, String age, String birthday, String bloodGroup,
                       String contact, String gender,String name, String id) {
        this.address = new SimpleStringProperty(address);
        this.age = new SimpleStringProperty(age);
        this.birthday = new SimpleStringProperty(birthday);
        this.bloodGroup = new SimpleStringProperty(bloodGroup);
        this.contact = new SimpleStringProperty(contact);
        this.gender = new SimpleStringProperty(gender);
        this.id = new SimpleStringProperty(id);
        this.name = new SimpleStringProperty(name);
    }

    // Getters and Setters
    

    public String getAddress() {
        return address.get();
    }

    public void setAddress(String address) {
        this.address.set(address);
    }

    public StringProperty addressProperty() {
        return address;
    }

    public String getAge() {
        return age.get();
    }

    public void setAge(String age) {
        this.age.set(age);
    }

    public StringProperty ageProperty() {
        return age;
    }

    public String getBirthday() {
        return birthday.get();
    }

    public void setBirthday(String birthday) {
        this.birthday.set(birthday);
    }

    public StringProperty birthdayProperty() {
        return birthday;
    }

    public String getBloodGroup() {
        return bloodGroup.get();
    }

    public void setBloodGroup(String bloodGroup) {
        this.bloodGroup.set(bloodGroup);
    }

    public StringProperty bloodGroupProperty() {
        return bloodGroup;
    }

    public String getContact() {
        return contact.get();
    }

    public void setContact(String contact) {
        this.contact.set(contact);
    }

    public StringProperty contactProperty() {
        return contact;
    }

    public String getGender() {
        return gender.get();
    }

    public void setGender(String gender) {
        this.gender.set(gender);
    }

    public StringProperty genderProperty() {
        return gender;
    }

    public String getId() {
        return id.get();
    }

    public void setId(String id) {
        this.id.set(id);
    }

    public StringProperty idProperty() {
        return id;
    }

    public String getName() {
        return name.get();
    }

    public void setName(String name) {
        this.name.set(name);
    }

    public StringProperty nameProperty() {
        return name;
    }

    // Method to get the data in a single line
    public String getPatientDataString() {
        return String.format("%s;%s;%s;%s;%s;%s;%s;%s",  getAddress(), getAge(),
                getBirthday(), getBloodGroup(), getContact(), getGender(), getName(), getId());
    }
}