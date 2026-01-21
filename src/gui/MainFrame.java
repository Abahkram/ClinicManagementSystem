package gui;

import service.*;

import javax.swing.*;

public class MainFrame extends JFrame {

    public MainFrame(
            PatientService patientService,
            DoctorService doctorService,
            AppointmentService appointmentService,
            PrescriptionService prescriptionService
    ) {
        setTitle("Clinic Management System");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTabbedPane tabbedPane = new JTabbedPane();

        tabbedPane.add("Patients", new PatientPanel(patientService));
        tabbedPane.add("Doctors", new DoctorPanel(doctorService));

        add(tabbedPane);
    }
}
