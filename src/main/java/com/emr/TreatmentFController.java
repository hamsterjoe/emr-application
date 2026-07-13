package com.emr;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Optional;

import com.emr.dataClass.TreatmentData;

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

public class TreatmentFController {

    @FXML
    private TableView<TreatmentData> treatmentTable;

    @FXML
    private TableColumn<TreatmentData, String> T_AssignedDoctor;

    @FXML
    private TableColumn<TreatmentData, String> T_Cost;

    @FXML
    private TableColumn<TreatmentData, String> T_EndDate;

    @FXML
    private TableColumn<TreatmentData, String> T_Equipment;

    @FXML
    private TableColumn<TreatmentData, String> T_Illness;

    @FXML
    private TableColumn<TreatmentData, String> T_StartDate;

    @FXML
    private Label prompt;
    
    private ObservableList<TreatmentData> treatmentList;


    @FXML
    public void initialize() {
        // Initializes the observable list
        treatmentList = FXCollections.observableArrayList();
        treatmentTable.setItems(treatmentList);

        // Initializes the table columns
        T_AssignedDoctor.setCellValueFactory(data -> data.getValue().T_AssignedDoctorProperty());
        T_Cost.setCellValueFactory(data -> data.getValue().T_CostProperty());
        T_EndDate.setCellValueFactory(data -> data.getValue().T_EndDateProperty());
        T_Equipment.setCellValueFactory(data -> data.getValue().T_EquipmentProperty());
        T_Illness.setCellValueFactory(data -> data.getValue().T_IllnessProperty());
        T_StartDate.setCellValueFactory(data -> data.getValue().T_StartDateProperty());

        loadTreatmentDataFromFile();
        
        // Set up event listener for handling cell editing
        T_AssignedDoctor.setCellFactory(TextFieldTableCell.forTableColumn()); // Allows editing the cell value
        T_AssignedDoctor.setOnEditCommit(event -> {
            // Get the edited value
            String editedValue = event.getNewValue();
            // Get the corresponding TreatmentData object
            TreatmentData editedData = event.getRowValue();
            // Update the property value
            editedData.setT_AssignedDoctor(editedValue);
        });

        T_Cost.setCellFactory(TextFieldTableCell.forTableColumn());
        T_Cost.setOnEditCommit(event -> {
            // Get the edited value
            String editedValue = event.getNewValue();
            // Get the corresponding TreatmentData object
            TreatmentData editedData = event.getRowValue();
            // Update the property value
            editedData.setT_Cost(editedValue);
        });
        
        T_EndDate.setCellFactory(TextFieldTableCell.forTableColumn());
        T_EndDate.setOnEditCommit(event -> {
            // Get the edited value
            String editedValue = event.getNewValue();
            // Get the corresponding TreatmentData object
            TreatmentData editedData = event.getRowValue();
            // Update the property value
            editedData.setT_EndDate(editedValue);
        });

        T_Equipment.setCellFactory(TextFieldTableCell.forTableColumn());
        T_Equipment.setOnEditCommit(event -> {
            // Get the edited value
            String editedValue = event.getNewValue();
            // Get the corresponding TreatmentData object
            TreatmentData editedData = event.getRowValue();
            // Update the property value
            editedData.setT_Equipment(editedValue);
        });
        
        T_Illness.setCellFactory(TextFieldTableCell.forTableColumn());
        T_Illness.setOnEditCommit(event -> {
            // Get the edited value
            String editedValue = event.getNewValue();
            // Get the corresponding TreatmentData object
            TreatmentData editedData = event.getRowValue();
            // Update the property value
            editedData.setT_Illness(editedValue);
        });

        T_StartDate.setCellFactory(TextFieldTableCell.forTableColumn());
        T_StartDate.setOnEditCommit(event -> {
            // Get the edited value
            String editedValue = event.getNewValue();
            // Get the corresponding TreatmentData object
            TreatmentData editedData = event.getRowValue();
            // Update the property value
            editedData.setT_StartDate(editedValue);
        });
    }

    // edit function 
    @FXML
    void ClckEdit(ActionEvent event) throws IOException {
        prompt.setText("Table is now editable");
        treatmentTable.setEditable(true);
    }

    // Goes back to home page
    @FXML
    void ClckBack(ActionEvent event) throws IOException {
        App.setRoot("Home Page 2");
    }

    // Add a row
    @FXML
    void ClckAdd(ActionEvent event) throws IOException {
        App.setRoot("Treatment_Create page");
    }

    // Delete a row
    @FXML
    void ClckDelete(ActionEvent event) throws IOException {
        TreatmentData selectedData = treatmentTable.getSelectionModel().getSelectedItem();
        if (selectedData != null) {
            Alert alert = new Alert(AlertType.CONFIRMATION);
            alert.setTitle("Confirmation Dialog");
            alert.setHeaderText("Are you sure you want to delete this item?");
            alert.setContentText("This action cannot be undone.");

            Optional<ButtonType> result = alert.showAndWait();
            if (result.get() == ButtonType.OK){
                int selectedIndex = treatmentTable.getSelectionModel().getSelectedIndex();
                treatmentTable.getItems().remove(selectedData);
                prompt.setText("Row Deleted");
                    if (selectedIndex < treatmentTable.getItems().size()) {
                        treatmentTable.getSelectionModel().select(selectedIndex);
                    } else if (!treatmentTable.getItems().isEmpty()) {
                    treatmentTable.getSelectionModel().selectLast();
                }
            }
        }
        else {
            prompt.setText("Please select the row to be deleted");
        }
    }

    // Loads the treatment data from the file
    private void loadTreatmentDataFromFile() {
        String dataFilePath = "src/main/resources/com/emr/dataFiles/treatmentData.txt";

        try (BufferedReader reader = new BufferedReader(new FileReader(dataFilePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(";");
                if (data.length >= 6) {
                    TreatmentData treatmentData = new TreatmentData(data[0], data[1], data[2], data[3], data[4], data[5]);
                    treatmentList.add(treatmentData);
                }
            }
        } catch (IOException e) {
            System.out.println("Error occurred while loading treatment data: " + e.getMessage());
        }
    }

    // Lets user save changes made within the table
    @FXML
    private void saveUpdatedDataToFile() {
        String dataFilePath = "src/main/resources/com/emr/dataFiles/treatmentData.txt";

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(dataFilePath))) {
            for (TreatmentData data : treatmentList) {
                writer.write(data.getDataString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error occurred while saving treatment data: " + e.getMessage());
        }
        prompt.setText("Changes successfully saved");
    }
}