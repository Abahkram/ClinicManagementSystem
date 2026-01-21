package model;

public class Patient {

    private int id;
    private String name;
    private int age;
    private String phone;
    private String medicalHistory;

    public Patient(int id, String name, int age, String phone, String medicalHistory) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.phone = phone;
        this.medicalHistory = medicalHistory;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getPhone() {
        return phone;
    }

    public String getMedicalHistory() {
        return medicalHistory;
    }

    @Override
    public String toString() {
        return "Patient{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
}
