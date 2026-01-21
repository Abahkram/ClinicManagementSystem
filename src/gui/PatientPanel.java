package gui;

import model.Patient;
import service.PatientService;
import util.IdGenerator;

import javax.swing.*;
import java.awt.*;

public class PatientPanel extends JPanel {

    private PatientService patientService;
    private JTextArea outputArea;

    public PatientPanel(PatientService patientService) {
        this.patientService = patientService;
        setLayout(new BorderLayout());

        // Top form
        JPanel formPanel = new JPanel(new GridLayout(5, 2));

        JTextField nameField = new JTextField();
        JTextField ageField = new JTextField();
        JTextField phoneField = new JTextField();
        JTextField historyField = new JTextField();

        formPanel.add(new JLabel("Name:"));
        formPanel.add(nameField);

        formPanel.add(new JLabel("Age:"));
        formPanel.add(ageField);

        formPanel.add(new JLabel("Phone:"));
        formPanel.add(phoneField);

        formPanel.add(new JLabel("Medical History:"));
        formPanel.add(historyField);

        JButton addButton = new JButton("Add Patient");
        formPanel.add(addButton);

        add(formPanel, BorderLayout.NORTH);

        // Output area
        outputArea = new JTextArea();
        outputArea.setEditable(false);
        add(new JScrollPane(outputArea), BorderLayout.CENTER);

        // Button action
        addButton.addActionListener(e -> {
            String name = nameField.getText();
            int age = Integer.parseInt(ageField.getText());
            String phone = phoneField.getText();
            String history = historyField.getText();

            Patient patient = new Patient(
                    IdGenerator.generateId(),
                    name,
                    age,
                    phone,
                    history
            );

            patientService.addPatient(patient);
            refreshPatients();
        });
    }

    private void refreshPatients() {
        outputArea.setText("");
        for (Patient p : patientService.getPatients()) {
            outputArea.append(p + "\n");
        }
    }
}
