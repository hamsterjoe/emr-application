package com.emr;

import com.emr.dataClass.DiagnosisData;
import com.emr.saveClass.storageMethods;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;

import java.io.IOException;

public class Diagnosis_CreateController {

    @FXML
    private TextField details;

    @FXML
    private DatePicker diagnosisDate;

    @FXML
    private TextField diagnosisName;

    @FXML
    private TextField symptons;

    @FXML
    private Button cancelButton;

    @FXML
    private Button doneButton;

    // Lets the user go back to Diagnosis Page
    @FXML
    void ClckCancel(ActionEvent event) throws IOException {
        App.setRoot("Diagnosis 2");
    }

    // Save the inputted credentials to the file
    @FXML
    void ClckDone(ActionEvent event) throws IOException {
        String diagnosisDateData = diagnosisDate.getValue().toString();
        String diagnosisNameData = diagnosisName.getText();
        String symptonsData = symptons.getText();
        String detailsData = details.getText();
        
        // Creating DiagnosisData object
        DiagnosisData diagnosisData = new DiagnosisData(diagnosisDateData, diagnosisNameData, symptonsData, detailsData);

        // Checking data input in console
        System.out.println(diagnosisData.getDataString());

        // Saving data into file
        String dataFilePath = "src\\main\\resources\\com\\emr\\dataFiles\\diagnosisData.txt";

        storageMethods store = new storageMethods();
        store.saveToFileD(dataFilePath, diagnosisData);

        // Goes back to Diagnosis Page upon clicking the save button 
        App.setRoot("Diagnosis 2");
    }
}