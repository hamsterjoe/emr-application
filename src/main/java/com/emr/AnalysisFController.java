package com.emr;

import com.emr.dataClass.AnalysisData;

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

public class AnalysisFController {
    @FXML
    private TableView<AnalysisData> analysisTable;

    @FXML
    private TableColumn<AnalysisData, String> A_Date;

    @FXML
    private TableColumn<AnalysisData, String> A_Equipment;

    @FXML
    private TableColumn<AnalysisData, String> A_ID;

    @FXML
    private TableColumn<AnalysisData, String> A_Result;

    @FXML
    private TableColumn<AnalysisData, String> A_Type;

    @FXML
    private Label prompt;

    private ObservableList<AnalysisData> analysisList;
    
    @FXML
    public void initialize() {
        // Initialize the analysis list
        analysisList = FXCollections.observableArrayList();
        analysisTable.setItems(analysisList);
        
        // Initialize table columns
        A_Date.setCellValueFactory(data -> data.getValue().analysisDateProperty());
        A_Equipment.setCellValueFactory(data -> data.getValue().equipmentProperty());
        A_ID.setCellValueFactory(data -> data.getValue().idProperty());
        A_Result.setCellValueFactory(data -> data.getValue().resultProperty());
        A_Type.setCellValueFactory(data -> data.getValue().typeProperty());
        
        loadAnalysisDataFromFile();
        
        // Set up event listener for handling cell editing
        A_Date.setCellFactory(TextFieldTableCell.forTableColumn()); // Allows editing the cell value
        A_Date.setOnEditCommit(event -> {
            // Get the edited value
            String editedValue = event.getNewValue();
            // Get the corresponding DiagnosisData object
            AnalysisData editedData = event.getRowValue();
            // Update the property value
            editedData.setAnalysisDate(editedValue);
        });
        
        A_Equipment.setCellFactory(TextFieldTableCell.forTableColumn()); // Allows editing the cell value
        A_Equipment.setOnEditCommit(event -> {
            // Get the edited value
            String editedValue = event.getNewValue();
            // Get the corresponding DiagnosisData object
            AnalysisData editedData = event.getRowValue();
            // Update the property value
            editedData.setAnalysisEquipment(editedValue);
        });
        
        A_ID.setCellFactory(TextFieldTableCell.forTableColumn()); // Allows editing the cell value
        A_ID.setOnEditCommit(event -> {
            // Get the edited value
            String editedValue = event.getNewValue();
            // Get the corresponding DiagnosisData object
            AnalysisData editedData = event.getRowValue();
            // Update the property value
            editedData.setAnalysisID(editedValue);
        });
        
        A_Result.setCellFactory(TextFieldTableCell.forTableColumn()); // Allows editing the cell value
        A_Result.setOnEditCommit(event -> {
            // Get the edited value
            String editedValue = event.getNewValue();
            // Get the corresponding DiagnosisData object
            AnalysisData editedData = event.getRowValue();
            // Update the property value
            editedData.setAnalysisResult(editedValue);
        });
        
        A_Type.setCellFactory(TextFieldTableCell.forTableColumn()); // Allows editing the cell value
        A_Type.setOnEditCommit(event -> {
            // Get the edited value
            String editedValue = event.getNewValue();
            // Get the corresponding DiagnosisData object
            AnalysisData editedData = event.getRowValue();
            // Update the property value
            editedData.setAnalysisType(editedValue);
        });
    }
    
    // Edit table data
    @FXML
    void ClckEdit(ActionEvent event) throws IOException {
        prompt.setText("Table is now editable");
        analysisTable.setEditable(true);
    }

    // Goes back to home page
    @FXML
    void ClckBack(ActionEvent event) throws IOException {
        App.setRoot("Home Page 2");
    }

    // Goes to the create analysis page
    @FXML
    void ClckAdd(ActionEvent event) throws IOException {
        App.setRoot("Analysis_Create page");
    }

    // Delete a row from the table
    @FXML
    void ClckDelete(ActionEvent event) throws IOException {
        AnalysisData selectedData = analysisTable.getSelectionModel().getSelectedItem();
        if (selectedData != null) {
            Alert alert = new Alert(AlertType.CONFIRMATION);
            alert.setTitle("Confirmation Dialog");
            alert.setHeaderText("Are you sure you want to delete this item?");
            alert.setContentText("This action cannot be undone.");

            Optional<ButtonType> result = alert.showAndWait();
            if (result.get() == ButtonType.OK){
                int selectedIndex = analysisTable.getSelectionModel().getSelectedIndex();
                analysisTable.getItems().remove(selectedData);
                prompt.setText("Row Deleted");
                    if (selectedIndex < analysisTable.getItems().size()) {
                        analysisTable.getSelectionModel().select(selectedIndex);
                    } else if (!analysisTable.getItems().isEmpty()) {
                    analysisTable.getSelectionModel().selectLast();
                }
            }
        }
        else {
            prompt.setText("Please select the row to be deleted");
        }
    }
    
    // Loads the analysis data from the file
    private void loadAnalysisDataFromFile() {
        String dataFilePath = "src/main/resources/com/emr/dataFiles/analysisData.txt";

        try (BufferedReader reader = new BufferedReader(new FileReader(dataFilePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(";");
                if (data.length >= 5) {
                    AnalysisData analysisData = new AnalysisData(data[0], data[1], data[2], data[3], data[4]);
                    analysisList.add(analysisData);
                }
            }
        } catch (IOException e) {
            System.out.println("Error occurred while loading analysis data: " + e.getMessage());
        }
    }
    
    // Save table changes
    @FXML
    private void saveUpdatedDataToFile() {
        String dataFilePath = "src/main/resources/com/emr/dataFiles/analysisData.txt";

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(dataFilePath))) {
            for (AnalysisData data : analysisList) {
                writer.write(data.getAnalysisData());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error occurred while saving analysis data: " + e.getMessage());
        }
        prompt.setText("Changes sucessfully saved");
    }
}
