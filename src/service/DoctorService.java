package service;

import model.Doctor;
import java.util.ArrayList;
import java.util.List;

public class DoctorService {

    private List<Doctor> doctors = new ArrayList<>();

    // Add doctor
    public void addDoctor(Doctor doctor) {
        doctors.add(doctor);
        System.out.println("Doctor added successfully.");
    }

    // Show all doctors (console)
    public void showAllDoctors() {
        if (doctors.isEmpty()) {
            System.out.println("No doctors found.");
            return;
        }
        for (Doctor d : doctors) {
            System.out.println(d);
        }
    }

    // Find doctor by ID
    public Doctor findDoctorById(int id) {
        for (Doctor d : doctors) {
            if (d.getId() == id) {
                return d;
            }
        }
        return null;
    }

    // ✅ ADD THIS METHOD HERE (inside the class)
    public List<Doctor> getDoctors() {
        return doctors;
    }
}
