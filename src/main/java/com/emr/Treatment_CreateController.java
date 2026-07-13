package com.emr;

import com.emr.dataClass.TreatmentData;
import com.emr.saveClass.storageMethods;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;

import java.io.IOException;

public class Treatment_CreateController {
    
    @FXML
    private TextField T_AssignedDoctor;

    @FXML
    private TextField T_Cost;

    @FXML
    private DatePicker T_EndDate;

    @FXML
    private TextField T_Equipment;

    @FXML
    private TextField T_Illness;

    @FXML
    private DatePicker T_StartDate;
    
    @FXML
    private Button cancelButton;

    @FXML
    private Button doneButton;

    // Lets the user go back to Treatment Page
    @FXML
    void ClckBack(ActionEvent event) throws IOException {
        App.setRoot("Treatment 2");
    }
     // Save user's input
    @FXML
    void ClckSave(ActionEvent event) throws IOException {

        String assignedDoctorData = T_AssignedDoctor.getText();
        String costData = T_Cost.getText();
        String endDateData = T_EndDate.getValue().toString();
        String equipmentData = T_Equipment.getText();
        String illnessData = T_Illness.getText();
        String startDateData = T_StartDate.getValue().toString();

        TreatmentData userInput = new TreatmentData(assignedDoctorData, costData, endDateData, equipmentData,
                illnessData, startDateData);

        // Checking data input in console
        System.out.println(userInput.getDataString());

        // Saving data into file
        String dataFilePath = "src\\main\\resources\\com\\emr\\dataFiles\\treatmentData.txt";

        storageMethods store = new storageMethods();
        store.saveToFileT(dataFilePath, userInput);

        // Goes back to patient page upon clicking save button
        App.setRoot("Treatment 2");
    }
}