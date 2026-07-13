package com.emr;

import com.emr.dataClass.ProcedureMedicationData;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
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

public class ProcedureMedicationFController {

    @FXML
    private TableView<ProcedureMedicationData> procedureMedicationTable;

    @FXML
    private TableColumn<ProcedureMedicationData, String> PM_Amount;

    @FXML
    private TableColumn<ProcedureMedicationData, String> PM_Date;

    @FXML
    private TableColumn<ProcedureMedicationData, String> PM_Frequency;

    @FXML
    private TableColumn<ProcedureMedicationData, String> PM_Precaution;

    @FXML
    private TableColumn<ProcedureMedicationData, String> PM_ProcedureType;

    @FXML
    private TableColumn<ProcedureMedicationData, String> PM_StaffSignature;

    @FXML
    private Label prompt;

    private ObservableList<ProcedureMedicationData> procedureMedicationList;

    @FXML
    public void initialize() {
        // Initialize the procedureMedicationList
        procedureMedicationList = FXCollections.observableArrayList();
        procedureMedicationTable.setItems(procedureMedicationList);

        // Initialize table columns
        PM_Amount.setCellValueFactory(data -> data.getValue().PM_AmountProperty());
        PM_Date.setCellValueFactory(data -> data.getValue().PM_DateProperty());
        PM_Frequency.setCellValueFactory(data -> data.getValue().PM_FrequencyProperty());
        PM_Precaution.setCellValueFactory(data -> data.getValue().PM_PrecautionProperty());
        PM_ProcedureType.setCellValueFactory(data -> data.getValue().PM_ProcedureTypeProperty());
        PM_StaffSignature.setCellValueFactory(data -> data.getValue().PM_StaffSignatureProperty());

        loadProcedureMedicationDataFromFile();

        // Set up event listener for handling cell editing
        PM_Amount.setCellFactory(TextFieldTableCell.forTableColumn());
        PM_Amount.setOnEditCommit(event -> {
            // Get the edited value
            String editedValue = event.getNewValue();
            // Get the corresponding ProcedureMedicationData object
            ProcedureMedicationData editedData = event.getRowValue();
            // Update the property value
            editedData.setPM_Amount(editedValue);
        });

        PM_Date.setCellFactory(TextFieldTableCell.forTableColumn());
        PM_Date.setOnEditCommit(event -> {
            // Get the edited value
            String editedValue = event.getNewValue();
            // Get the corresponding ProcedureMedicationData object
            ProcedureMedicationData editedData = event.getRowValue();
            // Update the property value
            editedData.setPM_Date(editedValue);
        });

        PM_Frequency.setCellFactory(TextFieldTableCell.forTableColumn());
        PM_Frequency.setOnEditCommit(event -> {
            // Get the edited value
            String editedValue = event.getNewValue();
            // Get the corresponding ProcedureMedicationData object
            ProcedureMedicationData editedData = event.getRowValue();
            // Update the property value
            editedData.setPM_Frequency(editedValue);
        });

        PM_Precaution.setCellFactory(TextFieldTableCell.forTableColumn());
        PM_Precaution.setOnEditCommit(event -> {
            // Get the edited value
            String editedValue = event.getNewValue();
            // Get the corresponding ProcedureMedicationData object
            ProcedureMedicationData editedData = event.getRowValue();
            // Update the property value
            editedData.setPM_Precaution(editedValue);
        });

        PM_ProcedureType.setCellFactory(TextFieldTableCell.forTableColumn());
        PM_ProcedureType.setOnEditCommit(event -> {
            // Get the edited value
            String editedValue = event.getNewValue();
            // Get the corresponding ProcedureMedicationData object
            ProcedureMedicationData editedData = event.getRowValue();
            // Update the property value
            editedData.setPM_ProcedureType(editedValue);
        });

        PM_StaffSignature.setCellFactory(TextFieldTableCell.forTableColumn());
        PM_StaffSignature.setOnEditCommit(event -> {
            // Get the edited value
            String editedValue = event.getNewValue();
            // Get the corresponding ProcedureMedicationData object
            ProcedureMedicationData editedData = event.getRowValue();
            // Update the property value
            editedData.setPM_StaffSignature(editedValue);
        });
    }

    // Edit table data
    @FXML
    void ClckEdit(ActionEvent event) throws IOException {
        prompt.setText("Table is now editable");
        procedureMedicationTable.setEditable(true);
    }

    // Goes back to home page
    @FXML
    void ClckBack(ActionEvent event) throws IOException {
        App.setRoot("Home Page 2");
    }

    // Goes to the procedure medication create page
    @FXML
    void ClckAdd(ActionEvent event) throws IOException {
        App.setRoot("Procedure _ Medical_Create page 3");
    }

    // Delete a row from the table 
    @FXML
    void ClckDelete(ActionEvent event) throws IOException {
        ProcedureMedicationData selectedData = procedureMedicationTable.getSelectionModel().getSelectedItem();
        if (selectedData != null) {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Confirmation Dialog");
            alert.setHeaderText("Are you sure you want to delete this item?");
            alert.setContentText("This action cannot be undone.");

            Optional<ButtonType> result = alert.showAndWait();
            if (result.isPresent() && result.get() == ButtonType.OK) {
                int selectedIndex = procedureMedicationTable.getSelectionModel().getSelectedIndex();
                procedureMedicationTable.getItems().remove(selectedData);
                prompt.setText("Row Deleted");
                if (selectedIndex < procedureMedicationTable.getItems().size()) {
                    procedureMedicationTable.getSelectionModel().select(selectedIndex);
                } else if (!procedureMedicationTable.getItems().isEmpty()) {
                    procedureMedicationTable.getSelectionModel().selectLast();
                }
            }
        } else {
            prompt.setText("Please select the row to be deleted");
        }
    }

    // Loads the procedure medication data from file
    @FXML
    private void loadProcedureMedicationDataFromFile() {
        String dataFilePath = "src/main/resources/com/emr/dataFiles/proceduremedicationData.txt";

        try (BufferedReader reader = new BufferedReader(new FileReader(dataFilePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(";");
                if (data.length >= 6) {
                    ProcedureMedicationData procedureMedicationData = new ProcedureMedicationData(
                            data[0], data[1], data[2], data[3], data[4], data[5]);
                    procedureMedicationList.add(procedureMedicationData);
                }
            }
        } catch (IOException e) {
            System.out.println("Error occurred while loading procedure medication data: " + e.getMessage());
        }
    }

    // Save the updated procedure medication data to file
    @FXML
    private void saveUpdatedDataToFile() {
        String dataFilePath = "src/main/resources/com/emr/dataFiles/proceduremedicationData.txt";

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(dataFilePath))) {
            for (ProcedureMedicationData data : procedureMedicationList) {
                writer.write(data.getAllProcedureMedicationData());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error occurred while saving procedure medication data: " + e.getMessage());
        }
        prompt.setText("Changes successfully saved");
    }
}
