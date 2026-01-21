import gui.MainFrame;
import service.*;

import javax.swing.SwingUtilities;

public class ClinicManagementSystem {

    public static void main(String[] args) {

        PatientService patientService = new PatientService();
        DoctorService doctorService = new DoctorService();
        AppointmentService appointmentService = new AppointmentService();
        PrescriptionService prescriptionService = new PrescriptionService();

        SwingUtilities.invokeLater(() -> {
            MainFrame frame = new MainFrame(
                    patientService,
                    doctorService,
                    appointmentService,
                    prescriptionService
            );
            frame.setVisible(true);
        });
    }
}
