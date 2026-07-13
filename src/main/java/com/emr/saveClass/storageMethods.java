package com.emr.saveClass;

import com.emr.dataClass.AnalysisData;
import com.emr.dataClass.DiagnosisData;
import com.emr.dataClass.MedicalHistoryData;
import com.emr.dataClass.PatientData;
import com.emr.dataClass.PatientTransferData;
import com.emr.dataClass.PaymentData;
import com.emr.dataClass.ProcedureMedicationData;
import com.emr.dataClass.TreatmentData;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class storageMethods {

    // Saves the Patient Data credentials inputted to file
    public void saveToFileP(String filePath, PatientData patientData) throws IOException {

        try {
            
            FileWriter fWriter = new FileWriter(filePath, true);
            //FileWriter fWriter = new FileWriter(file, true);
            PrintWriter writer = new PrintWriter(fWriter);

            System.out.println(patientData.getPatientDataString());

            writer.println(patientData.getPatientDataString());

            System.out.println("saveToFile executed!");
            writer.close();

        } catch (Exception e) {
            System.out.println("Problem occurs in saving file" + "\n" + e.getMessage());
        }
    }

    // Saves the Analysis Data credentials inputted to file
    public void saveToFileA(String filePath, AnalysisData analysisData) throws IOException {
        try {
            FileWriter fWriter = new FileWriter(filePath, true);
            PrintWriter writer = new PrintWriter(fWriter);

            System.out.println(analysisData.getAnalysisData());

            writer.println(analysisData.getAnalysisData());

            System.out.println("saveToFile executed!");
            writer.close();
        } catch (Exception e) {
            System.out.println("Problem occurs in saving file" + "\n" + e.getMessage());
        }
    }

    // Saves the Analysis Data credentials inputted to file
    public void saveToFileD(String filePath, DiagnosisData diagnosisData) throws IOException {
        try {
            FileWriter fWriter = new FileWriter(filePath, true);
            PrintWriter writer = new PrintWriter(fWriter);

            System.out.println(diagnosisData.getDataString());

            writer.println(diagnosisData.getDataString());

            System.out.println("saveToFile executed!");
            writer.close();
        } catch (Exception e) {
            System.out.println("Problem occurs in saving file" + "\n" + e.getMessage());
        }
    }

    // Saves the Medical History Data credentials inputted to file
    public void saveToFileMH(String filePath, MedicalHistoryData medicalHistoryData) throws IOException {
        try {
            FileWriter fileWriter = new FileWriter(filePath, true);
            PrintWriter writer = new PrintWriter(fileWriter);

            System.out.println(medicalHistoryData.getMedicalHistoryData());

            writer.println(medicalHistoryData.getMedicalHistoryData());

            System.out.println("saveToFile executed!");
            writer.close();

        } catch (Exception e) {
            System.out.println("Problem occurs in saving file" + "\n" + e.getMessage());
        }
    }

    // Saves the Patient Transfer Data credentials inputted to file
    public void saveToFilePT(String filePath, PatientTransferData transferData) throws IOException {
        try {
            FileWriter fileWriter = new FileWriter(filePath, true);
            PrintWriter writer = new PrintWriter(fileWriter);

            System.out.println(transferData.getPTDataString());

            writer.println(transferData.getPTDataString());

            System.out.println("saveToFile executed!");
            writer.close();
        } catch (Exception e) {
            System.out.println("Problem occurs while saving file" + "\n" + e.getMessage());
        }
    }

    // Saves the Payment credentials inputted to file
    public void saveToFilePY(String filePath, PaymentData paymentData) throws IOException {

        try {
            FileWriter fWriter = new FileWriter(filePath, true);
            PrintWriter writer = new PrintWriter(fWriter);

            System.out.println(paymentData.getDataString());

            writer.println(paymentData.getDataString());

            System.out.println("saveToFile executed!");
            writer.close();

        } catch (Exception e) {
            System.out.println("Problem occurs in saving file" + "\n" + e.getMessage());
        }
    }

    // Saves the Procedure Medication Data credentials inputted to file
    public void saveToFilePM(String filePath, ProcedureMedicationData Data) throws IOException {

        try {
            
            FileWriter fWriter = new FileWriter(filePath, true);
            //FileWriter fWriter = new FileWriter(file, true);
            PrintWriter writer = new PrintWriter(fWriter);

            System.out.println(Data.getAllProcedureMedicationData());

            writer.println(Data.getAllProcedureMedicationData());

            System.out.println("saveToFile executed!");
            writer.close();

        } catch (Exception e) {
            System.out.println("Problem occurs in saving file" + "\n" + e.getMessage());
        }
    }

    // Saves the Treatment Data credentials inputted to file
    public void saveToFileT(String filePath, TreatmentData treatmentData) throws IOException {

        try {
            
            FileWriter fWriter = new FileWriter(filePath, true);
            //FileWriter fWriter = new FileWriter(file, true);
            PrintWriter writer = new PrintWriter(fWriter);

            System.out.println(treatmentData.getDataString());

            writer.println(treatmentData.getDataString());

            System.out.println("saveToFile executed!");
            writer.close();

        } catch (Exception e) {
            System.out.println("Problem occurs in saving file" + "\n" + e.getMessage());
        }
    }
}
