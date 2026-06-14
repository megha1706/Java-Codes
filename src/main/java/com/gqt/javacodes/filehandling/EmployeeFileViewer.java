package com.gqt.javacodes.filehandling;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;

public class EmployeeFileViewer extends JFrame {

    private JTable employeeTable;
    private DefaultTableModel tableModel;
    private JButton loadBtn, resetBtn, closeBtn;

    public EmployeeFileViewer() {

        setTitle("Employee Information System");
        setSize(850, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        createUI();

        setVisible(true);
    }

    private void createUI() {

        JPanel buttonPanel = new JPanel();

        loadBtn = new JButton("Load Employee Data");
        resetBtn = new JButton("Reset");
        closeBtn = new JButton("Close");

        buttonPanel.add(loadBtn);
        buttonPanel.add(resetBtn);
        buttonPanel.add(closeBtn);

        add(buttonPanel, BorderLayout.NORTH);

        String[] columns = {
                "Employee ID",
                "Employee Name",
                "Age",
                "Designation",
                "Experience"
        };

        tableModel = new DefaultTableModel(columns, 0);

        employeeTable = new JTable(tableModel);

        JScrollPane pane = new JScrollPane(employeeTable);

        add(pane, BorderLayout.CENTER);

        loadBtn.addActionListener(e -> loadEmployeeData());

        resetBtn.addActionListener(e -> {
            tableModel.setRowCount(0);
            JOptionPane.showMessageDialog(this,
                    "All records removed.");
        });

        closeBtn.addActionListener(e -> dispose());
    }

    private void loadEmployeeData() {

        JFileChooser fileChooser = new JFileChooser();

        int option = fileChooser.showOpenDialog(this);

        if (option == JFileChooser.APPROVE_OPTION) {

            File selectedFile = fileChooser.getSelectedFile();

            tableModel.setRowCount(0);

            try (BufferedReader reader =
                         new BufferedReader(
                                 new FileReader(selectedFile))) {

                String record;

                while ((record = reader.readLine()) != null) {

                    String[] employeeInfo = record.split(",");

                    tableModel.addRow(employeeInfo);
                }

                JOptionPane.showMessageDialog(this,
                        "Employee records loaded successfully!");

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(this,
                        "Unable to read the file.");
            }
        }
    }

    public static void main(String[] args) {

        new EmployeeFileViewer();
    }
}

