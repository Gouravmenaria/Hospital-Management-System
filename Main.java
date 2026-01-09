import service.AppointmentService;
import service.DoctorService;
import service.PatientService;

public class Main {
    public static void main(String[] args) {

        PatientService ps = new PatientService();
        DoctorService ds = new DoctorService();
        AppointmentService as = new AppointmentService(ps, ds);

        ps.addPatient();
        ds.addDoctor();
        as.bookAppointment();
        ps.viewPatients();
    }
}

