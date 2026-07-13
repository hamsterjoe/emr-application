package com.emr;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Optional;

import com.emr.dataClass.MedicalHistoryData;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.TextFieldTableCell;

public class MedicalHistoryFController {

    @FXML
    private TableView<MedicalHistoryData> medicalHistoryTable;

    @FXML
    private TableColumn<MedicalHistoryData, String> MH_Date;

    @FXML
    private TableColumn<MedicalHistoryData, String> MH_Expert;

    @FXML
    private TableColumn<MedicalHistoryData, String> MH_MajorComplications;

    @FXML
    private TableColumn<MedicalHistoryData, String> MH_Observation;

    @FXML
    private TableColumn<MedicalHistoryData, String> MH_Time;

    @FXML
    private TableColumn<MedicalHistoryData, String> MH_TreatmentResults;

    @FXML
    private TableColumn<MedicalHistoryData, String> MH_Ward;

    private ObservableList<MedicalHistoryData> medicalHistoryList;

    @FXML
    private Label prompt;

    public void initialize() {
        // Initialize the medical history list
        medicalHistoryList = FXCollections.observableArrayList();
        medicalHistoryTable.setItems(medicalHistoryList);

        // Initialize table columns
        MH_Date.setCellValueFactory(data -> data.getValue().dateProperty());
        MH_Expert.setCellValueFactory(data -> data.getValue().expertProperty());
        MH_MajorComplications.setCellValueFactory(data -> data.getValue().majorComplicationsProperty());
        MH_Observation.setCellValueFactory(data -> data.getValue().observationProperty());
        MH_Time.setCellValueFactory(data -> data.getValue().timeProperty());
        MH_TreatmentResults.setCellValueFactory(data -> data.getValue().treatmentResultsProperty());
        MH_Ward.setCellValueFactory(data -> data.getValue().wardProperty());

        loadMedicalHistoryDataFromFile();

        // Set up event listener for handling cell editing
        MH_Ward.setCellFactory(TextFieldTableCell.forTableColumn());
        MH_Ward.setOnEditCommit(event -> {
            // Get the edited value
            String editedValue = event.getNewValue();
            // Get the corresponding MedicalHistoryData object
            MedicalHistoryData editedData = event.getRowValue();
            // Update the property value
            editedData.setWard(editedValue);
        });

        MH_TreatmentResults.setCellFactory(TextFieldTableCell.forTableColumn());
        MH_TreatmentResults.setOnEditCommit(event -> {
            // Get the edited value
            String editedValue = event.getNewValue();
            // Get the corresponding MedicalHistoryData object
            MedicalHistoryData editedData = event.getRowValue();
            // Update the property value
            editedData.setTreatmentResults(editedValue);
        });

        MH_Time.setCellFactory(TextFieldTableCell.forTableColumn());
        MH_Time.setOnEditCommit(event -> {
            // Get the edited value
            String editedValue = event.getNewValue();
            // Get the corresponding MedicalHistoryData object
            MedicalHistoryData editedData = event.getRowValue();
            // Update the property value
            editedData.setTime(editedValue);
        });

        MH_Observation.setCellFactory(TextFieldTableCell.forTableColumn());
        MH_Observation.setOnEditCommit(event -> {
            // Get the edited value
            String editedValue = event.getNewValue();
            // Get the corresponding MedicalHistoryData object
            MedicalHistoryData editedData = event.getRowValue();
            // Update the property value
            editedData.setObservation(editedValue);
        });

        MH_MajorComplications.setCellFactory(TextFieldTableCell.forTableColumn());
        MH_MajorComplications.setOnEditCommit(event -> {
            // Get the edited value
            String editedValue = event.getNewValue();
            // Get the corresponding MedicalHistoryData object
            MedicalHistoryData editedData = event.getRowValue();
            // Update the property value
            editedData.setMajorComplications(editedValue);
        });

        MH_Expert.setCellFactory(TextFieldTableCell.forTableColumn());
        MH_Expert.setOnEditCommit(event -> {
            // Get the edited value
            String editedValue = event.getNewValue();
            // Get the corresponding MedicalHistoryData object
            MedicalHistoryData editedData = event.getRowValue();
            // Update the property value
            editedData.setExpert(editedValue);
        });

        MH_Date.setCellFactory(TextFieldTableCell.forTableColumn());
        MH_Date.setOnEditCommit(event -> {
            // Get the edited value
            String editedValue = event.getNewValue();
            // Get the corresponding MedicalHistoryData object
            MedicalHistoryData editedData = event.getRowValue();
            // Update the property value
            editedData.setDate(editedValue);
        });
    }

    // Load medical history data from file
    private void loadMedicalHistoryDataFromFile() {
        String dataFilePath = "src/main/resources/com/emr/dataFiles/medicalhistoryData.txt";

        try (BufferedReader reader = new BufferedReader(new FileReader(dataFilePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(";");
                if (data.length >= 7) {
                    MedicalHistoryData historyData = new MedicalHistoryData(data[0], data[1], data[2], data[3], data[4], data[5], data[6]);
                    medicalHistoryList.add(historyData);
                }
            }
        } catch (IOException e) {
            System.out.println("Error occurred while loading medical history data: " + e.getMessage());
        }
    }

    // Save the updated medical history data to file
    @FXML
    private void saveUpdatedDataToFile() {
        String dataFilePath = "src\\main\\resources\\com\\emr\\dataFiles\\medicalhistoryData.txt";

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(dataFilePath))) {
            for (MedicalHistoryData data : medicalHistoryList) {
                writer.write(data.getMedicalHistoryData());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error occurred while saving medical history data: " + e.getMessage());
        }
        prompt.setText("Changes successfully saved");
    }

    // Goes back to the home page
    @FXML
    void ClckBack(ActionEvent event) throws IOException {
        App.setRoot("Home Page 2");
    }

    // Navigate to the create medical history page
    @FXML
    void ClckAdd(ActionEvent event) throws IOException {
        App.setRoot("Medical History_Create page 3");
    }

    // Delete a row from the table 
    @FXML
    void ClckDelete(ActionEvent event) throws IOException {
        MedicalHistoryData selectedData = medicalHistoryTable.getSelectionModel().getSelectedItem();
        if (selectedData != null) {
            Alert alert = new Alert(AlertType.CONFIRMATION);
            alert.setTitle("Confirmation Dialog");
            alert.setHeaderText("Are you sure you want to delete this item?");
            alert.setContentText("This action cannot be undone.");

            Optional<ButtonType> result = alert.showAndWait();
            if (result.get() == ButtonType.OK){
                int selectedIndex = medicalHistoryTable.getSelectionModel().getSelectedIndex();
                medicalHistoryTable.getItems().remove(selectedData);
                prompt.setText("Row Deleted");
                    if (selectedIndex < medicalHistoryTable.getItems().size()) {
                        medicalHistoryTable.getSelectionModel().select(selectedIndex);
                    } else if (!medicalHistoryTable.getItems().isEmpty()) {
                    medicalHistoryTable.getSelectionModel().selectLast();
                }
            }
        }
            else {
            prompt.setText("Please select the row to be deleted");
            }
    }

    // Edit the table data
    @FXML
    void ClckEdit(ActionEvent event) throws IOException {
        prompt.setText("Table is now editable");
        medicalHistoryTable.setEditable(true);
    }
}
