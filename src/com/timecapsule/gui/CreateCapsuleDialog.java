package com.timecapsule.gui;

import javax.swing.*;
import java.awt.*;
import com.timecapsule.service.CapsuleService;
import com.timecapsule.model.Capsule;
public class CreateCapsuleDialog extends JDialog {

    private JTextField titleField;
    private JTextArea messageArea;
    private JTextField unlockDateField;

    public CreateCapsuleDialog(JFrame parent){

        super(parent,"Create Capsule",true);

        setSize(450,350);
        setLocationRelativeTo(parent);

        initUI();
    }

    private void initUI(){

        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout(10,10));
        panel.setBorder(BorderFactory.createEmptyBorder(15,15,15,15));

        JPanel form = new JPanel(new GridLayout(6,1,10,10));

        JLabel titleLabel = new JLabel("Capsule Title");
        titleField = new JTextField();

        JLabel messageLabel = new JLabel("Message");
        messageArea = new JTextArea(4,20);

        JScrollPane scroll = new JScrollPane(messageArea);

        JLabel unlockLabel = new JLabel("Unlock Time (Format: 2026-04-01 12:00:00)");
        unlockDateField = new JTextField();
        unlockDateField.setToolTipText("Enter time like: 2026-04-01 12:00:00");

        form.add(titleLabel);
        form.add(titleField);
        form.add(messageLabel);
        form.add(scroll);
        form.add(unlockLabel);
        form.add(unlockDateField);

        panel.add(form,BorderLayout.CENTER);

        JPanel buttons = new JPanel();

        JButton saveBtn = new JButton("Save");

        saveBtn.addActionListener(e -> {

            String title = titleField.getText().trim();
            String message = messageArea.getText().trim();
            String unlockDate = unlockDateField.getText().trim();
            try {
                java.time.LocalDateTime.parse(
                        unlockDate,
                        java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
                );
            } catch(Exception ex){
                JOptionPane.showMessageDialog(this,
                        "Invalid time format!\nUse: yyyy-MM-dd HH:mm:ss\nExample: 2026-04-01 12:00:00");
                return;
            }

            if(title.isEmpty() || message.isEmpty() || unlockDate.isEmpty()){

                JOptionPane.showMessageDialog(this,"Please fill all fields");
                return;
            }

            Capsule capsule = CapsuleService.addCapsule(title,message,unlockDate);

            if(getParent() instanceof DashboardFrame){

                DashboardFrame dashboard = (DashboardFrame) getParent();

                java.time.LocalDateTime unlockTime =
                        java.time.LocalDateTime.parse(
                                unlockDate,
                                java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
                        );

                java.time.Duration duration =
                        java.time.Duration.between(java.time.LocalDateTime.now(), unlockTime);

                long hours = duration.toHours();
                long minutes = duration.toMinutes() % 60;
                long seconds = duration.getSeconds() % 60;

                String countdown = String.format("%02d:%02d:%02d", hours, minutes, seconds);

                dashboard.addCapsuleToTable(
                        capsule.getId(),
                        capsule.getTitle(),
                        unlockDate,
                        countdown,
                        "Locked"
                );
            }

            dispose();

        });
        JButton cancelBtn = new JButton("Cancel");

        buttons.add(saveBtn);
        buttons.add(cancelBtn);

        panel.add(buttons,BorderLayout.SOUTH);

        add(panel);

        cancelBtn.addActionListener(e -> dispose());
    }
}