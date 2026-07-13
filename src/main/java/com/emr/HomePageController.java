package com.emr;

import java.io.IOException;
import javafx.fxml.FXML;

public class HomePageController {

    // Switches to the Log In page
    @FXML
    private void ClckLogout() throws IOException { 
        App.setRoot("Log In 2"); 
    }
    
    // Switches to Patient page
    @FXML
    private void ClckPatient() throws IOException {
        App.setRoot("Patient 2");
    }

    // Switches to Treatment page
    @FXML
    private void ClckTreatment() throws IOException { 
        App.setRoot("Treatment 2");
    }

    // Switches to Medical History page
    @FXML
    private void ClckMedicalH() throws IOException {
        App.setRoot("Medical History 2");
    }

    // Switches to Diagnosis page
    @FXML
    private void ClckDiagnosis() throws IOException {
        App.setRoot("Diagnosis 2");
    }

    // Switches to the Analysis page
    @FXML
    private void ClckAnalysis() throws IOException {
        App.setRoot("Analysis 2");
    }

    // Switches to the Procedure & Medication page
    @FXML
    private void ClckPandM() throws IOException {
        App.setRoot("Procedure & Medication 2");
    }

    // Switches to the Payment page
    @FXML
    private void ClckPayment() throws IOException {
        App.setRoot("Payment 2");
    }

    // Switches to the Patient Transfer page
    @FXML
    private void ClckPatientT() throws IOException { 
        App.setRoot("Patient Transfer 2");
    }
}