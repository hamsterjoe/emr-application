package com.emr;

import com.emr.dataClass.MedicalHistoryData;
import com.emr.saveClass.storageMethods;

import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;

public class MedicalHistory_CreateController {

    @FXML
    private TextField attendingDoctorNurse;

    @FXML
    private DatePicker date;

    @FXML
    private TextField majorComplications;

    @FXML
    private TextField observation;

    @FXML
    private TextField time;

    @FXML
    private TextField treatment;

    @FXML
    private TextField ward;

    @FXML
    private Button saveButton;


    // Lets the user go back to Diagnosis Page
    @FXML
    void ClckBack(ActionEvent event) throws IOException {
        App.setRoot("Medical History 2");
    }


    // Save the inputted credentials to the file
    @FXML
    void ClckSave(ActionEvent event) throws IOException {
        String attendingDoctorNurseData = attendingDoctorNurse.getText();
        String dateData = date.getValue().toString();
        String majorComplicationsData = majorComplications.getText();
        String observationData = observation.getText();
        String timeData = time.getText();
        String treatmentData = treatment.getText();
        String wardData = ward.getText();

        MedicalHistoryData medicalhistorydata = new MedicalHistoryData(attendingDoctorNurseData, dateData, majorComplicationsData, observationData, timeData,
                treatmentData, wardData);

        // Checking data input in console
        System.out.println(medicalhistorydata.getMedicalHistoryData());

        // Saving data into file
        String filePath = "src/main/resources/com/emr/dataFiles/medicalhistoryData.txt";

        storageMethods store = new storageMethods();
        store.saveToFileMH(filePath, medicalhistorydata);

        // Goes back to medical history page upon clicking save button
        App.setRoot("Medical History 2");
    }
}