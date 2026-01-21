package model;

import java.time.LocalDate;

public class Prescription {

    private int id;
    private Patient patient;
    private String medication;
    private LocalDate date;

    public Prescription(int id, Patient patient, String medication, LocalDate date) {
        this.id = id;
        this.patient = patient;
        this.medication = medication;
        this.date = date;
    }

    public int getId() {
        return id;
    }

    public Patient getPatient() {
        return patient;
    }

    public String getMedication() {
        return medication;
    }

    public LocalDate getDate() {
        return date;
    }

    @Override
    public String toString() {
        return "Prescription{" +
                "id=" + id +
                ", patient=" + patient.getName() +
                ", medication='" + medication + '\'' +
                ", date=" + date +
                '}';
    }
}
