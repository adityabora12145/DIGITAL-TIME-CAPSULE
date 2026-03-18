package com.timecapsule.gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import com.timecapsule.service.CapsuleService;
import java.time.Duration;
import java.time.LocalDateTime;

public class DashboardFrame extends JFrame {

    private JTable table;
    private DefaultTableModel model;

    public DashboardFrame() {

        setTitle("Digital Time Capsule");
        setSize(900,500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        initUI();

        Timer timer = new Timer(1000, e -> updateCountdowns());
        timer.start();
    }



    private void initUI(){

        setLayout(new BorderLayout());

        // Header
        JPanel header = new JPanel();
        header.setBackground(new Color(40,40,40));
        header.setPreferredSize(new Dimension(900,60));

        JLabel title = new JLabel("Digital Time Capsule");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial",Font.BOLD,22));

        header.add(title);

        add(header,BorderLayout.NORTH);

        // Table
        String[] columns = {"ID","Title","Unlock Time","Countdown","Status"};

        model = new DefaultTableModel(columns,0);

        table = new JTable(model);
        table.setRowHeight(28);
        table.setFont(new Font("Segoe UI",Font.PLAIN,14));
        table.getTableHeader().setFont(new Font("Segoe UI",Font.BOLD,14));

        JScrollPane scrollPane = new JScrollPane(table);

        add(scrollPane,BorderLayout.CENTER);

        // Buttons
        JPanel bottom = new JPanel();

        JButton createBtn = createButton("Create Capsule");
        JButton openBtn = createButton("Open Capsule");
        JButton deleteBtn = createButton("Delete Capsule");
        deleteBtn.addActionListener(e -> {

            int selectedRow = table.getSelectedRow();

            if(selectedRow == -1){

                JOptionPane.showMessageDialog(this,"Please select a capsule to delete");
                return;

            }

            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to delete this capsule?",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION
            );

            if(confirm == JOptionPane.YES_OPTION){

                int id = (int) model.getValueAt(selectedRow,0);

                CapsuleService.deleteCapsule(id);

                model.removeRow(selectedRow);
            }

        });

        bottom.add(createBtn);
        bottom.add(openBtn);
        bottom.add(deleteBtn);

        add(bottom,BorderLayout.SOUTH);

        // Example row


        // Button action
        createBtn.addActionListener(e -> {

            CreateCapsuleDialog dialog = new CreateCapsuleDialog(this);
            dialog.setVisible(true);

        });
    }



    private JButton createButton(String text){

        JButton btn = new JButton(text);

        btn.setFont(new Font("Arial",Font.BOLD,14));
        btn.setFocusPainted(false);
        btn.setBackground(new Color(52,152,219));
        btn.setForeground(Color.WHITE);
        btn.setPreferredSize(new Dimension(150,40));

        return btn;
    }



    public void addCapsuleToTable(int id,String title,String unlockDate,String countdown,String status){

        model.addRow(new Object[]{
                id,
                title,
                unlockDate,
                countdown,
                status
        });

    }

    private String getRemainingTime(LocalDateTime unlockTime){

        Duration duration = Duration.between(LocalDateTime.now(), unlockTime);

        if(duration.isNegative()){
            return "Unlocked";
        }

        long hours = duration.toHours();
        long minutes = duration.toMinutes() % 60;
        long seconds = duration.getSeconds() % 60;

        return String.format("%02d:%02d:%02d",hours,minutes,seconds);
    }

    private void updateCountdowns(){

        for(int i=0;i<model.getRowCount();i++){

            String unlockTimeText = (String) model.getValueAt(i,2);

            try {

                LocalDateTime unlockTime = LocalDateTime.parse(unlockTimeText);

                String remaining = getRemainingTime(unlockTime);

                model.setValueAt(remaining,i,3);

                if(remaining.equals("Unlocked")){
                    model.setValueAt("Unlocked",i,4);
                }else{
                    model.setValueAt("Locked",i,4);
                }

            } catch (Exception ignored) {}

        }
    }
}