package com.emr;

import com.emr.dataClass.DiagnosisData;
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

public class DiagnosisFController {

    @FXML
    private TableView<DiagnosisData> diagnosisTable;

    @FXML
    private TableColumn<DiagnosisData, String> D_Date;

    @FXML
    private TableColumn<DiagnosisData, String> D_Details;

    @FXML
    private TableColumn<DiagnosisData, String> D_Name;

    @FXML
    private TableColumn<DiagnosisData, String> D_Symptoms;

    @FXML
    private Label prompt;
    
    private ObservableList<DiagnosisData> diagnosisList;

    @FXML
    public void initialize() {
        // Initialize the diagnosis list
        diagnosisList = FXCollections.observableArrayList();
        diagnosisTable.setItems(diagnosisList);

        // Initialize table columns
        D_Date.setCellValueFactory(data -> data.getValue().diagnosisDateProperty());
        D_Details.setCellValueFactory(data -> data.getValue().detailsProperty());
        D_Name.setCellValueFactory(data -> data.getValue().diagnosisNameProperty());
        D_Symptoms.setCellValueFactory(data -> data.getValue().symptomsProperty());

        loadDiagnosisDataFromFile();
        
        // Set up event listener for handling cell editing
        D_Name.setCellFactory(TextFieldTableCell.forTableColumn()); // Allows editing the cell value
        D_Name.setOnEditCommit(event -> {
            // Get the edited value
            String editedValue = event.getNewValue();
            // Get the corresponding DiagnosisData object
            DiagnosisData editedData = event.getRowValue();
            // Update the property value
            editedData.setDiagnosisName(editedValue);
        });

        D_Details.setCellFactory(TextFieldTableCell.forTableColumn());
        D_Details.setOnEditCommit(event -> {
            // Get the edited value
            String editedValue = event.getNewValue();
            // Get the corresponding DiagnosisData object
            DiagnosisData editedData = event.getRowValue();
            // Update the property value
            editedData.setDetails(editedValue);
        });
        
        D_Symptoms.setCellFactory(TextFieldTableCell.forTableColumn());
        D_Symptoms.setOnEditCommit(event -> {
            // Get the edited value
            String editedValue = event.getNewValue();
            // Get the corresponding DiagnosisData object
            DiagnosisData editedData = event.getRowValue();
            // Update the property value
            editedData.setSymptoms(editedValue);
        });

        D_Date.setCellFactory(TextFieldTableCell.forTableColumn());
        D_Date.setOnEditCommit(event -> {
            // Get the edited value
            String editedValue = event.getNewValue();
            // Get the corresponding DiagnosisData object
            DiagnosisData editedData = event.getRowValue();
            // Update the property value
            editedData.setDiagnosisDate(editedValue);
        });
    }

    // Edit table data
    @FXML
    void ClckEdit(ActionEvent event) throws IOException {
        prompt.setText("Table is now editable");
        diagnosisTable.setEditable(true);
    }

    // Goes back to home page
    @FXML
    void ClckBack(ActionEvent event) throws IOException {
        App.setRoot("Home Page 2");
    }

    // Goes to diagnosis create page
    @FXML
    void ClckAdd(ActionEvent event) throws IOException {
        App.setRoot("Diagnosis_Create page");
    }

    // Delete a row from the table
    @FXML
    void ClckDelete(ActionEvent event) throws IOException {
        DiagnosisData selectedData = diagnosisTable.getSelectionModel().getSelectedItem();
        if (selectedData != null) {
            Alert alert = new Alert(AlertType.CONFIRMATION);
            alert.setTitle("Confirmation Dialog");
            alert.setHeaderText("Are you sure you want to delete this item?");
            alert.setContentText("This action cannot be undone.");

            Optional<ButtonType> result = alert.showAndWait();
            if (result.get() == ButtonType.OK){
                int selectedIndex = diagnosisTable.getSelectionModel().getSelectedIndex();
                diagnosisTable.getItems().remove(selectedData);
                prompt.setText("Row Deleted");
                    if (selectedIndex < diagnosisTable.getItems().size()) {
                        diagnosisTable.getSelectionModel().select(selectedIndex);
                    } else if (!diagnosisTable.getItems().isEmpty()) {
                    diagnosisTable.getSelectionModel().selectLast();
                }
            }
        }
        else {
            prompt.setText("Please select the row to be deleted");
        }
    }

    // Loads the diagnosis data from file
    private void loadDiagnosisDataFromFile() {
        String dataFilePath = "src/main/resources/com/emr/dataFiles/diagnosisData.txt";

        try (BufferedReader reader = new BufferedReader(new FileReader(dataFilePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(";");
                if (data.length >= 4) {
                    DiagnosisData diagnosisData = new DiagnosisData(data[0], data[1], data[2], data[3]);
                    diagnosisList.add(diagnosisData);
                }
            }
        } catch (IOException e) {
            System.out.println("Error occurred while loading diagnosis data: " + e.getMessage());
        }
    }

    // Save the uopdated diagnosis data to file
    @FXML
    private void saveUpdatedDataToFile() {
        String dataFilePath = "src/main/resources/com/emr/dataFiles/diagnosisData.txt";

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(dataFilePath))) {
            for (DiagnosisData data : diagnosisList) {
                writer.write(data.getDataString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error occurred while saving diagnosis data: " + e.getMessage());
        }
        prompt.setText("Changes sucessfully saved");
    }
}