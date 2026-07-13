package com.emr;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Optional;
import com.emr.dataClass.PatientData;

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



public class PatientFController {
    
    @FXML
    private TableView<PatientData> patientTable;

    @FXML
    private TableColumn<PatientData, String> P_Name;

    @FXML
    private TableColumn<PatientData, String> P_Age;

    @FXML
    private TableColumn<PatientData, String> P_IDColumn;

    @FXML
    private TableColumn<PatientData, String> P_Gender;

    @FXML
    private TableColumn<PatientData, String> P_Birthday;

    @FXML
    private TableColumn<PatientData, String> P_BloodGroup;

    @FXML
    private TableColumn<PatientData, String> P_Address;

    @FXML
    private TableColumn<PatientData, String> P_Contact;

    @FXML
    private Label prompt;

    private ObservableList<PatientData> patientList;

    
    public void initialize() {
        // Initializes the patientList
        patientList = FXCollections.observableArrayList();
        patientTable.setItems(patientList);

        // Initializes the table columns
        P_IDColumn.setCellValueFactory(data -> data.getValue().idProperty());
        P_Name.setCellValueFactory(data -> data.getValue().nameProperty());
        P_Age.setCellValueFactory(data -> data.getValue().ageProperty());
        P_Gender.setCellValueFactory(data -> data.getValue().genderProperty());
        P_Birthday.setCellValueFactory(data -> data.getValue().birthdayProperty());
        P_BloodGroup.setCellValueFactory(data -> data.getValue().bloodGroupProperty());
        P_Address.setCellValueFactory(data -> data.getValue().addressProperty());
        P_Contact.setCellValueFactory(data -> data.getValue().contactProperty());

        loadPatientDataFromFile();
        
        // Set up event listener for handling cell editing
        P_Name.setCellFactory(TextFieldTableCell.forTableColumn());
        P_Name.setOnEditCommit(event -> {
            // Get the edited value
            String editedValue = event.getNewValue();
            // Get the corresponding PatientData object
            PatientData editedData = event.getRowValue();
            // Update the property value
            editedData.setName(editedValue);
        });

        // Set up event listener for handling cell editing
        P_Age.setCellFactory(TextFieldTableCell.forTableColumn());
        P_Age.setOnEditCommit(event -> {
            // Get the edited value
            String editedValue = event.getNewValue();
            // Get the corresponding PatientData object
            PatientData editedData = event.getRowValue();
            // Update the property value
            editedData.setAge(editedValue);
        });

        // Set up event listener for handling cell editing
        P_Gender.setCellFactory(TextFieldTableCell.forTableColumn());
        P_Gender.setOnEditCommit(event -> {
            // Get the edited value
            String editedValue = event.getNewValue();
            // Get the corresponding PatientData object
            PatientData editedData = event.getRowValue();
            // Update the property value
            editedData.setGender(editedValue);
        });

        // Set up event listener for handling cell editing
        P_Birthday.setCellFactory(TextFieldTableCell.forTableColumn());
        P_Birthday.setOnEditCommit(event -> {
            // Get the edited value
            String editedValue = event.getNewValue();
            // Get the corresponding PatientData object
            PatientData editedData = event.getRowValue();
            // Update the property value
            editedData.setBirthday(editedValue);
        });

        // Set up event listener for handling cell editing
        P_BloodGroup.setCellFactory(TextFieldTableCell.forTableColumn());
        P_BloodGroup.setOnEditCommit(event -> {
            // Get the edited value
            String editedValue = event.getNewValue();
            // Get the corresponding PatientData object
            PatientData editedData = event.getRowValue();
            // Update the property value
            editedData.setBloodGroup(editedValue);
        });

        // Set up event listener for handling cell editing
        P_Address.setCellFactory(TextFieldTableCell.forTableColumn());
        P_Address.setOnEditCommit(event -> {
            // Get the edited value
            String editedValue = event.getNewValue();
            // Get the corresponding PatientData object
            PatientData editedData = event.getRowValue();
            // Update the property value
            editedData.setAddress(editedValue);
        });

        // Set up event listener for handling cell editing
        P_Contact.setCellFactory(TextFieldTableCell.forTableColumn());
        P_Contact.setOnEditCommit(event -> {
            // Get the edited value
            String editedValue = event.getNewValue();
            // Get the corresponding PatientData object
            PatientData editedData = event.getRowValue();
            // Update the property value
            editedData.setContact(editedValue);
        });

        // Set up event listener for handling cell editing
        P_IDColumn.setCellFactory(TextFieldTableCell.forTableColumn());
        P_IDColumn.setOnEditCommit(event -> {
            // Get the edited value
            String editedValue = event.getNewValue();
            // Get the corresponding PatientData object
            PatientData editedData = event.getRowValue();
            // Update the property value
            editedData.setId(editedValue);
        });
    }


    // Loads the patient data from file
    private void loadPatientDataFromFile() {
        String dataFilePath = "src/main/resources/com/emr/dataFiles/patientData.txt";

        try (BufferedReader reader = new BufferedReader(new FileReader(dataFilePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(";");
                if (data.length >= 8) {
                    PatientData patientData = new PatientData(data[0], data[1], data[2], data[3], data[4], data[5], data[6], data[7]);
                    patientList.add(patientData);
                }
            }
        } catch (IOException e) {
            System.out.println("Error occurred while loading patient data: " + e.getMessage());
        }
    }

    // Goes back to the home page
    @FXML
    void ClckBack(ActionEvent event) throws IOException { //Lets the user go back to Home page
        App.setRoot("Home Page 2");
    }

    // Goes to the create patient page
    @FXML
    void ClckAdd(ActionEvent event) throws IOException {
        App.setRoot("Patient_Create page");
    }

    // Edit the table data
    @FXML
    void ClckEdit(ActionEvent event) throws IOException {
        prompt.setText("Table is now editable");
        patientTable.setEditable(true);
    }
    
    // Save the updated patient data to file
    @FXML
    private void saveUpdatedDataToFile() {
        String dataFilePath = "src/main/resources/com/emr/dataFiles/patientData.txt";

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(dataFilePath))) {
            for (PatientData data : patientList) {
                writer.write(data.getPatientDataString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error occurred while saving patient data: " + e.getMessage());
        }
        prompt.setText("Changes successfully saved");
    }

    // Delete a row from the table
    @FXML
    void ClckDelete(ActionEvent event) throws IOException {
        PatientData selectedData = patientTable.getSelectionModel().getSelectedItem();
        if (selectedData != null) {
            Alert alert = new Alert(AlertType.CONFIRMATION);
            alert.setTitle("Confirmation Dialog");
            alert.setHeaderText("Are you sure you want to delete this item?");
            alert.setContentText("This action cannot be undone.");

            Optional<ButtonType> result = alert.showAndWait();
            if (result.get() == ButtonType.OK){
                int selectedIndex = patientTable.getSelectionModel().getSelectedIndex();
                patientTable.getItems().remove(selectedData);
                prompt.setText("Row Deleted");
                    if (selectedIndex < patientTable.getItems().size()) {
                        patientTable.getSelectionModel().select(selectedIndex);
                    } else if (!patientTable.getItems().isEmpty()) {
                    patientTable.getSelectionModel().selectLast();
                }
            }
        }
        else {
            prompt.setText("Please select the row to be deleted");
        }
    }
}
