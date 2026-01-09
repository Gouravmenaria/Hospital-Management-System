package service;

import model1.Doctor;
import model1.Patient;
import util.InputUtil;

public class AppointmentService {

    private PatientService patientService;
    private DoctorService doctorService;

    public AppointmentService(PatientService ps, DoctorService ds) {
        this.patientService = ps;
        this.doctorService = ds;
    }

    public void bookAppointment() {
        int pid = InputUtil.getInt("Enter patient ID: ");
        int did = InputUtil.getInt("Enter doctor ID: ");

        Patient patient = patientService.getPatientById(pid);
        Doctor doctor = doctorService.getDoctorById(did);

        if (patient == null || doctor == null) {
            System.out.println("Invalid Patient or Doctor ID!");
            return;
        }

        System.out.println("Appointment Booked Successfully!");
        System.out.println(patient);
        System.out.println(doctor);
    }
}


