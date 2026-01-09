package service;

import java.util.ArrayList;
import model1.Patient;
import util.InputUtil;

public class PatientService {

    private ArrayList<Patient> patients = new ArrayList<>();
    private int patientId = 1;

    public void addPatient() {
        String name = InputUtil.getString("Enter patient name: ");
        int age = InputUtil.getInt("Enter age: ");
        String disease = InputUtil.getString("Enter disease: ");

        Patient patient = new Patient(patientId++, name, age, disease);
        patients.add(patient);

        System.out.println("Patient added successfully!");
    }

    public void viewPatients() {
        if (patients.isEmpty()) {
            System.out.println("No patients found.");
            return;
        }

        for (Patient p : patients) {
            System.out.println(p);
        }
    }

    public Patient getPatientById(int id) {
        for (Patient p : patients) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }
}

