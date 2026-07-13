package com.emr;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class LogInController {

    String Username;
    String Password;
    int ln;

    // Username and password for the two users, doctor and nurse
    private String Ruser = "doctor";   
    private String Rpass = "doctor123"; 
    private String Ruser1 = "nurse";
    private String Rpass1 = "nurse123";

    @FXML
    private Button Login;

    @FXML
    private TextField PassW;

    @FXML
    private TextField UserN;

    @FXML
    private Label WrongUP;

    // Login button
    @FXML
    void Log(ActionEvent event) throws IOException, InvocationTargetException {
        // Checks if the username and password are correct
        if (PassW.getText().toString().equals(Rpass) && UserN.getText().toString().equals(Ruser) || PassW.getText().toString().equals(Rpass1) && UserN.getText().toString().equals(Ruser1)) {
            App.setRoot("Home Page 2");
         }
        // Checks if the username and password are empty
        else if (PassW.getText().isEmpty() || UserN.getText().isEmpty()) {
            WrongUP.setText("Please enter a username and password.");
        }
        // Checks if the username and password are wrong
        else {
            WrongUP.setText("The password or username entered is wrong, Please try again.");
          
        }
    }

    // Close button to close application
    @FXML
    void Close(ActionEvent e) {
        Platform.exit();
    }
}



