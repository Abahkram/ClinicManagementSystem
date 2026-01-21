package gui;

import model.Doctor;
import service.DoctorService;
import util.IdGenerator;

import javax.swing.*;
import java.awt.*;

public class DoctorPanel extends JPanel {

    private DoctorService doctorService;
    private JTextArea outputArea;

    public DoctorPanel(DoctorService doctorService) {
        this.doctorService = doctorService;
        setLayout(new BorderLayout());

        JPanel formPanel = new JPanel(new GridLayout(3, 2));

        JTextField nameField = new JTextField();
        JTextField specializationField = new JTextField();

        formPanel.add(new JLabel("Name:"));
        formPanel.add(nameField);

        formPanel.add(new JLabel("Specialization:"));
        formPanel.add(specializationField);

        JButton addButton = new JButton("Add Doctor");
        formPanel.add(addButton);

        add(formPanel, BorderLayout.NORTH);

        outputArea = new JTextArea();
        outputArea.setEditable(false);
        add(new JScrollPane(outputArea), BorderLayout.CENTER);

        addButton.addActionListener(e -> {
            Doctor doctor = new Doctor(
                    IdGenerator.generateId(),
                    nameField.getText(),
                    specializationField.getText()
            );

            doctorService.addDoctor(doctor);
            refreshDoctors();
        });
    }

    private void refreshDoctors() {
        outputArea.setText("");
        for (Doctor d : doctorService.getDoctors()) {
            outputArea.append(d + "\n");
        }
    }
}
