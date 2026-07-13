package com.emr;

import com.emr.dataClass.PaymentData;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.TextFieldTableCell;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Optional;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonType;

public class PaymentFController {

    @FXML
    private TableView<PaymentData> paymentTable;

    @FXML
    private TableColumn<PaymentData, String> PY_Amount;

    @FXML
    private TableColumn<PaymentData, String> PY_Date;

    @FXML
    private TableColumn<PaymentData, String> PY_ID;

    @FXML
    private TableColumn<PaymentData, String> PY_Method;

    @FXML
    private TableColumn<PaymentData, String> PY_TreatmentType;

    @FXML
    private TableColumn<PaymentData, String> P_ID;
    
    @FXML
    private Label prompt;

    private ObservableList<PaymentData> paymentList;
    
    @FXML
    public void initialize() {
        // Initialize the payment list
        paymentList = FXCollections.observableArrayList();
        paymentTable.setItems(paymentList);
        
         // Initialize table columns
        PY_Amount.setCellValueFactory(data -> data.getValue().PY_AmountProperty());
        PY_Date.setCellValueFactory(data -> data.getValue().PY_DateProperty());
        PY_ID.setCellValueFactory(data -> data.getValue().PY_IDProperty());
        PY_Method.setCellValueFactory(data -> data.getValue().PY_MethodProperty());
        PY_TreatmentType.setCellValueFactory(data -> data.getValue().PY_TreatmentTypeProperty());
        P_ID.setCellValueFactory(data -> data.getValue().P_IDProperty());
        
        loadPaymentDataFromFile();
        
        // Set up event listener for handling cell editing
        PY_Amount.setCellFactory(TextFieldTableCell.forTableColumn()); // Allows editing the cell value
        PY_Amount.setOnEditCommit(event -> {
            // Get the edited value
            String editedValue = event.getNewValue();
            // Get the corresponding PaymentData object
            PaymentData editedData = event.getRowValue();
            // Update the property value
            editedData.setPY_Amount(editedValue);         
        });
            
        PY_Date.setCellFactory(TextFieldTableCell.forTableColumn()); // Allows editing the cell value
        PY_Date.setOnEditCommit(event -> {
            // Get the edited value
            String editedValue = event.getNewValue();
            // Get the corresponding PaymentData object
            PaymentData editedData = event.getRowValue();
            // Update the property value
            editedData.setPY_Date(editedValue);
        });
            
        PY_ID.setCellFactory(TextFieldTableCell.forTableColumn()); // Allows editing the cell value
        PY_ID.setOnEditCommit(event -> {
            // Get the edited value
            String editedValue = event.getNewValue();
            // Get the corresponding PaymentData object
            PaymentData editedData = event.getRowValue();
            // Update the property value
            editedData.setPY_ID(editedValue);
        });
            
        PY_Method.setCellFactory(TextFieldTableCell.forTableColumn()); // Allows editing the cell value
        PY_Method.setOnEditCommit(event -> {
            // Get the edited value
            String editedValue = event.getNewValue();
            // Get the corresponding PaymentData object
            PaymentData editedData = event.getRowValue();
            // Update the property value
            editedData.setPY_Method(editedValue);
        });

            
        PY_TreatmentType.setCellFactory(TextFieldTableCell.forTableColumn()); // Allows editing the cell value
        PY_TreatmentType.setOnEditCommit(event -> {
            // Get the edited value
            String editedValue = event.getNewValue();
            // Get the corresponding PaymentData object
            PaymentData editedData = event.getRowValue();
            // Update the property value
            editedData.setPY_TreatmentType(editedValue);
        });

        P_ID.setCellFactory(TextFieldTableCell.forTableColumn()); // Allows editing the cell value
        P_ID.setOnEditCommit(event -> {
            // Get the edited value
            String editedValue = event.getNewValue();
            // Get the corresponding PaymentData object
            PaymentData editedData = event.getRowValue();
            // Update the property value
            editedData.setP_ID(editedValue);
        });
        
    }
    
    // Edit the table data
    @FXML
    void ClckEdit(ActionEvent event) throws IOException {
        prompt.setText("Table is now editable");
        paymentTable.setEditable(true);
    }
    
    // Goes back to home page
    @FXML
    void ClckBack(ActionEvent event) throws IOException { //Lets the user go back to Home page
        App.setRoot("Home Page 2");
    }
    
    // Goes to the create payment page
    @FXML
    void ClckAdd(ActionEvent event) throws IOException {
        App.setRoot("Payment_Create page");
    }

    
    // Delete a row from the table
    @FXML
    void ClckDelete(ActionEvent event) throws IOException {
    PaymentData selectedData = paymentTable.getSelectionModel().getSelectedItem();
    if (selectedData != null) {
        Alert alert = new Alert(AlertType.CONFIRMATION);
        alert.setTitle("Confirmation Dialog");
        alert.setHeaderText("Are you sure you want to delete this item?");
        alert.setContentText("This action cannot be undone.");

        Optional<ButtonType> result = alert.showAndWait();
        if (result.get() == ButtonType.OK) {
            int selectedIndex = paymentTable.getSelectionModel().getSelectedIndex();
            paymentTable.getItems().remove(selectedData);
            prompt.setText("Row Deleted");
            if (selectedIndex < paymentTable.getItems().size()) {
                paymentTable.getSelectionModel().select(selectedIndex);
            } else if (!paymentTable.getItems().isEmpty()) {
                paymentTable.getSelectionModel().selectLast();
            }
        }
    }   
        else {
            prompt.setText("Please select the row to be deleted");
        }
    }

    // loads the payment data from the file
    private void loadPaymentDataFromFile() {
        String dataFilePath = "src/main/resources/com/emr/dataFiles/paymentData.txt";

        try (BufferedReader reader = new BufferedReader(new FileReader(dataFilePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(";");
                if (data.length >= 4) {
                    PaymentData paymentData = new PaymentData(data[0], data[1], data[2], data[3], data[4], data[5]);
                    paymentList.add(paymentData);
                }
            }
        } catch (IOException e) {
            System.out.println("Error occurred while loading payment data: " + e.getMessage());
        }
    }
    
    // Save the updated patient data to file
    @FXML
    private void saveUpdatedDataToFile() {
        String dataFilePath = "src/main/resources/com/emr/dataFiles/paymentData.txt";

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(dataFilePath))) {
            for (PaymentData data : paymentList) {
                writer.write(data.getDataString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error occurred while saving payment data: " + e.getMessage());
        }
        prompt.setText("Changes sucessfully saved");
    }
}