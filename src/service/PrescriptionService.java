package service;

import model.Prescription;
import java.util.ArrayList;
import java.util.List;

public class PrescriptionService {

    private List<Prescription> prescriptions = new ArrayList<>();

    // Add prescription
    public void addPrescription(Prescription prescription) {
        prescriptions.add(prescription);
        System.out.println("Prescription created successfully.");
    }

    // Show all prescriptions
    public void showAllPrescriptions() {
        if (prescriptions.isEmpty()) {
            System.out.println("No prescriptions found.");
            return;
        }
        for (Prescription p : prescriptions) {
            System.out.println(p);
        }
    }
}
