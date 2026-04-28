package com.timecapsule.gui;

import javax.swing.*;
import java.awt.*;

import com.timecapsule.model.Capsule;
import com.timecapsule.service.CapsuleService;

public class EditCapsuleDialog extends JDialog {

    private JTextField titleField;
    private JTextArea messageArea;
    private JTextField unlockDateField;
    private JPasswordField passwordField;
    private String selectedFilePath;

    public EditCapsuleDialog(JFrame parent, Capsule capsule){

        super(parent,"Edit Capsule",true);

        setSize(450,450);
        setLocationRelativeTo(parent);

        selectedFilePath = capsule.getFilePath();

        initUI(capsule);
    }

    private void initUI(Capsule capsule){

        JPanel panel = new JPanel(new BorderLayout(10,10));
        panel.setBorder(BorderFactory.createEmptyBorder(15,15,15,15));

        JPanel form = new JPanel(new GridLayout(10,1,10,10));

        titleField = new JTextField(capsule.getTitle());

        messageArea = new JTextArea(capsule.getMessage());
        JScrollPane scroll = new JScrollPane(messageArea);

        unlockDateField = new JTextField(capsule.getUnlockTime().toString());

        passwordField = new JPasswordField();

        JButton uploadBtn = new JButton("Change File");
        JLabel fileLabel = new JLabel(
                selectedFilePath != null ? selectedFilePath : "No file"
        );

        uploadBtn.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();
            if(chooser.showOpenDialog(this)==JFileChooser.APPROVE_OPTION){
                selectedFilePath = chooser.getSelectedFile().getAbsolutePath();
                fileLabel.setText(chooser.getSelectedFile().getName());
            }
        });

        form.add(new JLabel("Title"));
        form.add(titleField);
        form.add(new JLabel("Message"));
        form.add(scroll);
        form.add(new JLabel("Unlock Time (yyyy-MM-dd HH:mm:ss)"));
        form.add(unlockDateField);
        form.add(new JLabel("New Password (optional)"));
        form.add(passwordField);
        form.add(uploadBtn);
        form.add(fileLabel);

        panel.add(form,BorderLayout.CENTER);

        JPanel buttons = new JPanel();

        JButton updateBtn = new JButton("Update");
        JButton cancelBtn = new JButton("Cancel");

        updateBtn.addActionListener(e -> {

            String title = titleField.getText().trim();
            String message = messageArea.getText().trim();
            String unlockDate = unlockDateField.getText().trim();
            String password = new String(passwordField.getPassword());

            if(title.isEmpty() || message.isEmpty() || unlockDate.isEmpty()){
                JOptionPane.showMessageDialog(this,"Fill all fields");
                return;
            }

            java.time.LocalDateTime newTime;

            try {
                newTime = java.time.LocalDateTime.parse(
                        unlockDate,
                        java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
                );
            } catch(Exception ex){
                JOptionPane.showMessageDialog(this,"Invalid date format!");
                return;
            }

            if(newTime.isBefore(java.time.LocalDateTime.now())){
                JOptionPane.showMessageDialog(this,"Cannot set past date/time!");
                return;
            }

            CapsuleService.updateCapsule(
                    capsule.getId(),
                    title,
                    message,
                    unlockDate,
                    password,
                    selectedFilePath
            );

            JOptionPane.showMessageDialog(this,"Updated successfully!");
            dispose();
        });

        cancelBtn.addActionListener(e -> dispose());

        buttons.add(updateBtn);
        buttons.add(cancelBtn);

        panel.add(buttons,BorderLayout.SOUTH);

        add(panel);
    }
}