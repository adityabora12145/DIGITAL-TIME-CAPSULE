package com.timecapsule.gui;

import javax.swing.*;
import java.awt.*;
import com.timecapsule.service.CapsuleService;
import com.timecapsule.model.Capsule;

public class CreateCapsuleDialog extends JDialog {

    private JTextField titleField;
    private JTextArea messageArea;
    private JTextField unlockDateField;
    private JPasswordField passwordField;
    private String selectedFilePath = null;

    public CreateCapsuleDialog(JFrame parent){

        super(parent,"Create Capsule",true);

        setSize(450,450);
        setLocationRelativeTo(parent);

        initUI();
    }

    private void initUI(){

        JPanel panel = new JPanel(new BorderLayout(10,10));
        panel.setBorder(BorderFactory.createEmptyBorder(15,15,15,15));

        JPanel form = new JPanel(new GridLayout(10,1,10,10));

        JLabel titleLabel = new JLabel("Capsule Title");
        titleField = new JTextField();

        JLabel messageLabel = new JLabel("Message");
        messageArea = new JTextArea(4,20);
        JScrollPane scroll = new JScrollPane(messageArea);

        JLabel unlockLabel = new JLabel("Unlock Time (Format: 2026-04-01 12:00:00)");
        unlockDateField = new JTextField();

        JLabel passwordLabel = new JLabel("Password (optional)");
        passwordField = new JPasswordField();

        JButton uploadBtn = new JButton("Upload File");
        JLabel fileLabel = new JLabel("No file selected");

        uploadBtn.addActionListener(e -> {
            JFileChooser fileChooser = new JFileChooser();
            int result = fileChooser.showOpenDialog(this);

            if(result == JFileChooser.APPROVE_OPTION){
                java.io.File file = fileChooser.getSelectedFile();
                selectedFilePath = file.getAbsolutePath();
                fileLabel.setText(file.getName());
            }
        });

        form.add(titleLabel);
        form.add(titleField);
        form.add(messageLabel);
        form.add(scroll);
        form.add(unlockLabel);
        form.add(unlockDateField);
        form.add(passwordLabel);
        form.add(passwordField);
        form.add(uploadBtn);
        form.add(fileLabel);

        panel.add(form,BorderLayout.CENTER);

        JPanel buttons = new JPanel();

        JButton saveBtn = new JButton("Save");
        JButton cancelBtn = new JButton("Cancel");

        saveBtn.addActionListener(e -> {

            String title = titleField.getText().trim();
            String message = messageArea.getText().trim();
            String unlockDate = unlockDateField.getText().trim();
            String password = new String(passwordField.getPassword());


            java.time.LocalDateTime unlockTime;

            try {
                unlockTime = java.time.LocalDateTime.parse(
                        unlockDate,
                        java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
                );
            } catch(Exception ex){
                JOptionPane.showMessageDialog(this,
                        "Invalid format!\nUse: yyyy-MM-dd HH:mm:ss\nExample: 2026-04-01 12:00:00");
                return;
            }

            if(unlockTime.isBefore(java.time.LocalDateTime.now())){
                JOptionPane.showMessageDialog(this,
                        "Unlock time must be in the future!");
                return;
            }


            if(title.isEmpty() || message.isEmpty() || unlockDate.isEmpty()){
                JOptionPane.showMessageDialog(this,"Fill all fields");
                return;
            }

            Capsule capsule = CapsuleService.addCapsule(
                    title,
                    message,
                    unlockDate,
                    password,
                    selectedFilePath
            );

            if(getParent() instanceof DashboardFrame){

                DashboardFrame dashboard = (DashboardFrame) getParent();

                dashboard.refreshTable();
            }

            dispose();
        });

        cancelBtn.addActionListener(e -> dispose());

        buttons.add(saveBtn);
        buttons.add(cancelBtn);

        panel.add(buttons,BorderLayout.SOUTH);

        add(panel);
    }
}