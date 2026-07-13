package com.emr;

import com.emr.dataClass.PatientTransferData;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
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
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;

public class PatientTransferFController {

    @FXML
    private TableView<PatientTransferData> transferTable;

    @FXML
    private TableColumn<PatientTransferData, String> PT_Date;

    @FXML
    private TableColumn<PatientTransferData, String> PT_FromDate;

    @FXML
    private TableColumn<PatientTransferData, String> PT_FromHospital;

    @FXML
    private TableColumn<PatientTransferData, String> PT_ToDate;

    @FXML
    private TableColumn<PatientTransferData, String> PT_ToHospital;

    @FXML
    private TableColumn<PatientTransferData, String> P_ID;
    
    @FXML
    private Label prompt;

    private ObservableList<PatientTransferData> transferList;
   

    @FXML
    public void initialize() {
        // Initialize the patient transfer list
        transferList = FXCollections.observableArrayList();
        transferTable.setItems(transferList);

        // Initializes table columns
        PT_Date.setCellValueFactory(data -> data.getValue().pt_DateProperty());
        PT_FromDate.setCellValueFactory(data -> data.getValue().pt_FromDateProperty());
        PT_FromHospital.setCellValueFactory(data -> data.getValue().pt_FromHospitalProperty());
        PT_ToDate.setCellValueFactory(data -> data.getValue().pt_ToDateProperty());
        PT_ToHospital.setCellValueFactory(data -> data.getValue().pt_ToHospitalProperty());
        P_ID.setCellValueFactory(data -> data.getValue().p_IDProperty());

        loadPTDataFromFile();

        // Set up event listener for handling cell editing
        PT_FromDate.setCellFactory(TextFieldTableCell.forTableColumn());
        PT_FromDate.setOnEditCommit(event -> {
            // Get the edited value
            String editedValue = event.getNewValue();
            // Get the corresponding PatientTransferData object
            PatientTransferData editedData = event.getRowValue();
            // Update the property value
            editedData.setPt_FromDate(editedValue);
        });

        PT_FromHospital.setCellFactory(TextFieldTableCell.forTableColumn());
        PT_FromHospital.setOnEditCommit(event -> {
            // Get the edited value
            String editedValue = event.getNewValue();
            // Get the corresponding PatientTransferData object
            PatientTransferData editedData = event.getRowValue();
            // Update the property value
            editedData.setPt_FromHospital(editedValue);
        });

        PT_ToDate.setCellFactory(TextFieldTableCell.forTableColumn());
        PT_ToDate.setOnEditCommit(event -> {
            // Get the edited value
            String editedValue = event.getNewValue();
            // Get the corresponding PatientTransferData object
            PatientTransferData editedData = event.getRowValue();
            // Update the property value
            editedData.setPt_ToDate(editedValue);
        });

        PT_ToHospital.setCellFactory(TextFieldTableCell.forTableColumn());
        PT_ToHospital.setOnEditCommit(event -> {
            // Get the edited value
            String editedValue = event.getNewValue();
            // Get the corresponding PatientTransferData object
            PatientTransferData editedData = event.getRowValue();
            //Update the property value
            editedData.setPt_ToHospital(editedValue);
        });
        
        
        PT_Date.setCellFactory(TextFieldTableCell.forTableColumn());
        PT_Date.setOnEditCommit(event -> {
            // Get the edited value
            String editedValue = event.getNewValue();
            // Get the corresponding PatientTransferData object
            PatientTransferData editedData = event.getRowValue();
            //Update the property value
            editedData.setPt_Date(editedValue);
        });
        
        P_ID.setCellFactory(TextFieldTableCell.forTableColumn());
        P_ID.setOnEditCommit(event -> {
            // Get the edited value
            String editedValue = event.getNewValue();
            // Get the corresponding PatientTransferData object
            PatientTransferData editedData = event.getRowValue();
            //Update the property value
            editedData.setP_ID(editedValue);
        });
    }
        
    // Edit the table
    @FXML
    void ClckEdit(ActionEvent event) throws IOException {
        prompt.setText("Table is now editable");
        transferTable.setEditable(true);
    }

     // Goes back to home page
    @FXML
    void ClckBack(ActionEvent event) throws IOException {
        App.setRoot("Home Page 2");
    }

    // Goes to the patient transfer create page
    @FXML
    void ClckAdd(ActionEvent event) throws IOException {
        App.setRoot("Patient Transfer_Create page");
    }

    // Delete a row from the table
    @FXML
    void ClckDelete(ActionEvent event) {
        PatientTransferData selectedData = transferTable.getSelectionModel().getSelectedItem();
         if (selectedData != null) {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Confirmation Dialog");
            alert.setHeaderText("Are you sure you want to delete this item?");
            alert.setContentText("This action cannot be undone.");

            Optional<ButtonType> result = alert.showAndWait();
            if (result.get() == ButtonType.OK){
                int selectedIndex = transferTable.getSelectionModel().getSelectedIndex();
                transferTable.getItems().remove(selectedData);
                prompt.setText("Row Deleted");
                    if (selectedIndex < transferTable.getItems().size()) {
                        transferTable.getSelectionModel().select(selectedIndex);
                    } else if (!transferTable.getItems().isEmpty()) {
                    transferTable.getSelectionModel().selectLast();
                }
            }
        }
        else {
            prompt.setText("Please select the row to be deleted");
        }
    }

    // Loads the patient transfer data from file
    private void loadPTDataFromFile() {
        String dataFilePath = "src/main/resources/com/emr/dataFiles/patienttransferData.txt";

        try (BufferedReader reader = new BufferedReader(new FileReader(dataFilePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(";");
                if (data.length >= 6) {
                    PatientTransferData transferData = new PatientTransferData(data[0], data[1], data[2], data[3],data[4],data[5]);
                    transferList.add(transferData);
                }
            }
        } catch (IOException e) {
            System.out.println("Error occurred while loading diagnosis data: " + e.getMessage());
        }
    }
    
     // Save the updated patient transfer data to file
    @FXML
    private void saveUpdatedDataToFile() {
        String dataFilePath = "src/main/resources/com/emr/dataFiles/patienttransferData.txt";

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(dataFilePath))) {
            for (PatientTransferData data : transferList) {
                writer.write(data.getPTDataString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error occurred while saving diagnosis data: " + e.getMessage());
        }
        prompt.setText("Changes successfully saved");
    }
    
}