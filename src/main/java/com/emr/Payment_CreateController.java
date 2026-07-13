package com.emr;

import com.emr.dataClass.PaymentData;
import com.emr.saveClass.storageMethods;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;

import java.io.IOException;

public class Payment_CreateController {

    

    @FXML
    private TextField patientID;

    @FXML
    private TextField paymentAmount;

    @FXML
    private DatePicker paymentDate;

    @FXML
    private TextField paymentID;

    @FXML
    private TextField paymentMethod;

    @FXML
    private TextField treatmentType;
    
    @FXML
    private Button cancelButton;

    @FXML
    private Button doneButton;
    
    
    // Lets the user go back to Payment Page
    @FXML
    void ClckBack(ActionEvent event) throws IOException {
        App.setRoot("Payment 2");
    }

    @FXML
    void ClckSave(ActionEvent event) throws IOException {

        String amountData = paymentAmount.getText();
        String dateData = paymentDate.getValue().toString();
        String idData = patientID.getText();
        String methodData = paymentMethod.getText();
        String treatmentTypeData = treatmentType.getText();
        String patientIDData = patientID.getText();

        // Creating new object of PaymentData
        PaymentData userInput = new PaymentData(amountData, dateData, idData, methodData, treatmentTypeData,
                patientIDData);

        // Checking data input in console
        System.out.println(userInput.getDataString());

        // Saving data into file
        String datafilePath = "src\\main\\resources\\com\\emr\\dataFiles\\paymentData.txt";

        storageMethods store = new storageMethods();
        store.saveToFilePY(datafilePath, userInput);

        App.setRoot("Payment 2");
    }
}