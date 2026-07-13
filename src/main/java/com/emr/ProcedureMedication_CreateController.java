package com.emr;

import com.emr.dataClass.ProcedureMedicationData;
import com.emr.saveClass.storageMethods;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;

import java.io.IOException;

public class ProcedureMedication_CreateController {

    @FXML
    private TextField pmAmount;

    @FXML
    private DatePicker pmDate;

    @FXML
    private TextField pmFrequency;

    @FXML
    private TextField pmPrecaution;

    @FXML
    private TextField pmProcedureType;

    @FXML
    private TextField pmStaffSignature;

    @FXML
    private Button cancelButton;

    @FXML
    private Button doneButton;

    // Lets the user go back to Procedure and Medication Page
    @FXML
    void ClckCancel(ActionEvent event) throws IOException {
        App.setRoot("Procedure & Medication 2");
    }

    // Save the inputted credentials to the file
    @FXML
    void ClckDone(ActionEvent event) throws IOException {
        String pmAmountData = pmAmount.getText();
        String pmDateData = pmDate.getValue().toString();
        String pmFrequencyData = pmFrequency.getText();
        String pmPrecautionData = pmPrecaution.getText();
        String pmProcedureTypeData = pmProcedureType.getText();
        String pmStaffSignatureData = pmStaffSignature.getText();

        ProcedureMedicationData procedureMedicationData = new ProcedureMedicationData(pmAmountData, pmDateData,
                pmFrequencyData, pmPrecautionData, pmProcedureTypeData, pmStaffSignatureData);

        // Getting all data from procedureMedicationData
        String allProcedureMedicationData = procedureMedicationData.getAllProcedureMedicationData();

        // Checking data input in console
        System.out.println(allProcedureMedicationData);

        // Saving data into file
        String dataFilePath = "src\\main\\resources\\com\\emr\\dataFiles\\proceduremedicationData.txt";

        storageMethods store = new storageMethods();
        store.saveToFilePM(dataFilePath, procedureMedicationData);

        // Goes back to patient page upon clicking save button
        App.setRoot("Procedure & Medication 2");
    }

}
