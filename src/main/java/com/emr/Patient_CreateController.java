package com.emr;

import com.emr.dataClass.PatientData;
import com.emr.saveClass.storageMethods;

import java.io.IOException;
import java.time.LocalDate;
import java.time.Period;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;

public class Patient_CreateController {

    @FXML
    private RadioButton BGA;

    @FXML
    private RadioButton BGAB;

    @FXML
    private RadioButton BGB;

    @FXML
    private RadioButton BGO;

    @FXML
    private TextField city;

    @FXML
    private TextField contactNumber;

    @FXML
    private TextField country;

    @FXML
    private DatePicker dateOfBirth; 

    @FXML
    private RadioButton femaleTick;

    @FXML
    private TextField firstName;

    @FXML
    private TextField lastName;

    @FXML
    private RadioButton maleTick;

    @FXML
    private TextField patientID;

    @FXML
    private TextField postal;

    @FXML
    private TextField region;

    @FXML
    private TextField streetAddress1;

    @FXML
    private TextField streetAddress2;


    // Lets the user go back to patient page
    @FXML
    void ClckBack(ActionEvent event) throws IOException {
        App.setRoot("Patient 2");
        
    }

    // Save the inputted credentials to the file
    @FXML
    void ClckSave(ActionEvent event) throws IOException {

        // Name
        String firstName_data = firstName.getText();
        String lastName_data = lastName.getText();

        String sex;
        if (femaleTick.isSelected())
            sex = "Female";
        else
            sex = "Male";

        // Age
        LocalDate birthDate = dateOfBirth.getValue();
        String dateOfBirth_data = birthDate.toString();
        LocalDate currentDate = LocalDate.now();

        int age = Period.between(birthDate, currentDate).getYears();
        String age_data = Integer.toString(age);

        String contactNumber_data = contactNumber.getText();

        // Blood group
        String bloodGroup;
        if (BGA.isSelected())
            bloodGroup = "Blood Group A";
        else if (BGB.isSelected())
            bloodGroup = "Blood Group B";
        else if (BGAB.isSelected())
            bloodGroup = "Blood Group AB";
        else if (BGO.isSelected())
            bloodGroup = "Blood Group O";
        else 
            bloodGroup = "";

        // Address group
        String address = streetAddress1.getText() + ", " + streetAddress2.getText() + ", " + city.getText() + ", "
                + region.getText() + ", " + postal.getText() + ", " + country.getText();

        //PatientID
        String pID = patientID.getText();

        // Creating PatientData object
        PatientData patientData = new PatientData(address, age_data, dateOfBirth_data,bloodGroup, contactNumber_data, sex, (lastName_data + " " + firstName_data),pID);

        //Checking data input in console
        System.out.println(patientData.getPatientDataString());       

        // Saving data into file
        String datafilePath = "src\\main\\resources\\com\\emr\\dataFiles\\patientData.txt";
        
        storageMethods store = new storageMethods();
        store.saveToFileP(datafilePath, patientData);

        // Goes back to patient page upon clicking save button
        App.setRoot("Patient 2");
    }
}
