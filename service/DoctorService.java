package service;

import java.util.ArrayList;
import model1.Doctor;
import util.InputUtil;

public class DoctorService {

    private ArrayList<Doctor> doctors = new ArrayList<>();
    private int doctorId = 1;

    public void addDoctor() {
        String name = InputUtil.getString("Enter doctor name: ");
        String spec = InputUtil.getString("Enter specialization: ");

        Doctor doctor = new Doctor(doctorId++, name, spec);
        doctors.add(doctor);

        System.out.println("Doctor added successfully!");
    }

    public Doctor getDoctorById(int id) {
        for (Doctor d : doctors) {
            if (d.getId() == id) {
                return d;
            }
        }
        return null;
    }
}


