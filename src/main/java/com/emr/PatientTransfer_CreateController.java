package com.emr;

import com.emr.dataClass.PatientTransferData;
import com.emr.saveClass.storageMethods;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;

import java.io.IOException;

public class PatientTransfer_CreateController {

    @FXML
    private DatePicker transferDate;

    @FXML
    private DatePicker fromDate;

    @FXML
    private TextField fromHospital;

    @FXML
    private DatePicker toDate;

    @FXML
    private TextField toHospital;

    @FXML
    private TextField patientID;

    @FXML
    private Button cancelButton;

    @FXML
    private Button doneButton;

    // Lets the user go back to Patient Transfer Page
    @FXML
    void ClckCancel(ActionEvent event) throws IOException {
        App.setRoot("Patient Transfer 2");
    }

    // Save the inputted credentials to the file
    @FXML
    void ClckDone(ActionEvent event) throws IOException {
        String transferDateData = transferDate.getValue().toString();
        String fromDateData = fromDate.getValue().toString();
        String fromHospitalData = fromHospital.getText();
        String toDateData = toDate.getValue().toString();
        String toHospitalData = toHospital.getText();
        String patientIDData = patientID.getText();
        
        // Creating PatientTransferData object
        PatientTransferData transferData = new PatientTransferData(transferDateData, fromDateData, fromHospitalData,
                toDateData, toHospitalData, patientIDData);

        // Checking data input in console
        System.out.println(transferData.getPTDataString());

        // Saving data into file
        String dataFilePath = "src\\main\\resources\\com\\emr\\dataFiles\\patienttransferData.txt";

        storageMethods store = new storageMethods();
        store.saveToFilePT(dataFilePath, transferData);

        // Goes back to patient page upon clicking save button
        App.setRoot("Patient Transfer 2");
    }
}
