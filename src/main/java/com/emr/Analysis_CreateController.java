package com.emr;

import com.emr.dataClass.AnalysisData;
import com.emr.saveClass.storageMethods;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;

import java.io.IOException;

public class Analysis_CreateController {

    @FXML
    private DatePicker testDate;

    @FXML
    private TextField testEquipment;

    @FXML
    private TextField testID;

    @FXML
    private TextField testResult;

    @FXML
    private TextField testType;

    @FXML
    private Button cancelButton;

    @FXML
    private Button doneButton;

    // Lets the user go back to Analysis Page
    @FXML
    void ClckCancel(ActionEvent event) throws IOException {
        App.setRoot("Analysis 2");
    }

    // Save the inputted credentials to the file
    @FXML
    void ClckDone(ActionEvent event) throws IOException {
        String testDateData = testDate.getValue().toString();
        String testEquipmentData = testEquipment.getText();
        String testIDData = testID.getText();
        String testResultData = testResult.getText();
        String testTypeData = testType.getText();

        // Creating DiagnosisData object
        AnalysisData analysisData = new AnalysisData(testDateData, testEquipmentData, testIDData, testResultData, testTypeData);

        // Checking data input in console
        System.out.println(analysisData.getAnalysisData());

        // Saving data into file
        String dataFilePath = "src\\main\\resources\\com\\emr\\dataFiles\\analysisData.txt";

        storageMethods store = new storageMethods();
        store.saveToFileA(dataFilePath, analysisData);

        // direct the page back to analysis form page 
        App.setRoot("Analysis 2");
    }
}