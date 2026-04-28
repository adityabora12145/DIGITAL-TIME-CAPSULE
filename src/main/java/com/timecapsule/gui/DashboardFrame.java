package com.timecapsule.gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

import com.timecapsule.service.CapsuleService;
import com.timecapsule.security.PasswordUtils;
import com.timecapsule.model.Capsule;
import com.timecapsule.dao.AccessLogDAO;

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

        Timer timer = new Timer(1000, e -> updateStatus());
        timer.start();
    }

    private void initUI(){

        setLayout(new BorderLayout());

        JPanel header = new JPanel();
        header.setBackground(new Color(40,40,40));
        header.setPreferredSize(new Dimension(900,60));

        JLabel title = new JLabel("Digital Time Capsule");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial",Font.BOLD,22));

        header.add(title);
        add(header,BorderLayout.NORTH);

        String[] columns = {"ID","Title","Unlock Time","Status"};

        model = new DefaultTableModel(columns,0);
        table = new JTable(model);

        table.getColumnModel().getColumn(3).setCellRenderer(new StatusCellRenderer());

        add(new JScrollPane(table),BorderLayout.CENTER);

        loadTableData();

        JPanel bottom = new JPanel();

        JButton createBtn = createButton("Create Capsule");
        JButton openBtn = createButton("Open Capsule");
        JButton editBtn = createButton("Edit Capsule");
        JButton deleteBtn = createButton("Delete Capsule");
        JButton logsBtn = createButton("View Logs");

        createBtn.addActionListener(e -> {
            new CreateCapsuleDialog(this).setVisible(true);
            refreshTable();
        });

        openBtn.addActionListener(e -> {

            int row = table.getSelectedRow();
            if(row == -1){
                JOptionPane.showMessageDialog(this,"Select a capsule");
                return;
            }

            int id = (int) model.getValueAt(row,0);

            Capsule capsule = CapsuleService.getCapsules()
                    .stream()
                    .filter(c -> c.getId()==id)
                    .findFirst()
                    .orElse(null);

            if(capsule == null) return;

            boolean unlocked = LocalDateTime.now().isAfter(capsule.getUnlockTime())
                    || capsule.isManuallyUnlocked();

            if(!unlocked){

                if(capsule.getPasswordHash() == null){
                    AccessLogDAO.logAccess(id,"FAILED");
                    JOptionPane.showMessageDialog(this,"Capsule is locked!");
                    return;
                }

                String input = JOptionPane.showInputDialog(this,"Enter password:");

                if(input == null ||
                        !PasswordUtils.verifyPassword(input, capsule.getPasswordHash())){

                    AccessLogDAO.logAccess(id,"FAILED");
                    JOptionPane.showMessageDialog(this,"Wrong password!");
                    return;
                }

                CapsuleService.unlockCapsule(id);
                capsule.setManuallyUnlocked(true);
            }

            AccessLogDAO.logAccess(id,"SUCCESS");
            model.setValueAt("Unlocked", row, 3);

            new CapsuleViewerDialog(this,capsule).setVisible(true);
        });

        editBtn.addActionListener(e -> {

            int row = table.getSelectedRow();
            if(row == -1){
                JOptionPane.showMessageDialog(this,"Select a capsule");
                return;
            }

            int id = (int) model.getValueAt(row,0);

            Capsule capsule = CapsuleService.getCapsules()
                    .stream()
                    .filter(c -> c.getId()==id)
                    .findFirst()
                    .orElse(null);

            if(capsule == null) return;

            new EditCapsuleDialog(this,capsule).setVisible(true);
            refreshTable();
        });

        deleteBtn.addActionListener(e -> {

            int row = table.getSelectedRow();
            if(row == -1){
                JOptionPane.showMessageDialog(this,"Select a capsule first");
                return;
            }

            int id = (int) model.getValueAt(row,0);

            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to delete this capsule?",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION
            );

            if(confirm == JOptionPane.YES_OPTION){

                CapsuleService.deleteCapsule(id);

                AccessLogDAO.logAccess(id,"DELETED");

                refreshTable();
            }
        });

        logsBtn.addActionListener(e -> {
            new LogsViewerFrame().setVisible(true);
        });

        bottom.add(createBtn);
        bottom.add(openBtn);
        bottom.add(editBtn);
        bottom.add(deleteBtn);
        bottom.add(logsBtn);

        add(bottom,BorderLayout.SOUTH);
    }

    private void loadTableData(){

        for (Capsule c : CapsuleService.getCapsules()) {

            boolean unlocked =
                    LocalDateTime.now().isAfter(c.getUnlockTime())
                            || c.isManuallyUnlocked();

            String status = unlocked ? "Unlocked" : "Locked";

            model.addRow(new Object[]{
                    c.getId(),
                    c.getTitle(),
                    c.getUnlockTime(),
                    status
            });
        }
    }

    public void refreshTable(){
        model.setRowCount(0);
        loadTableData();
    }

    private JButton createButton(String text){
        JButton btn = new JButton(text);
        btn.setPreferredSize(new Dimension(150,40));
        return btn;
    }

    private void updateStatus(){

        for(int i=0;i<model.getRowCount();i++){

            int id = (int) model.getValueAt(i,0);

            Capsule capsule = CapsuleService.getCapsules()
                    .stream()
                    .filter(c -> c.getId()==id)
                    .findFirst()
                    .orElse(null);

            if(capsule != null){

                if(LocalDateTime.now().isAfter(capsule.getUnlockTime())
                        || capsule.isManuallyUnlocked()){

                    model.setValueAt("Unlocked",i,3);

                } else {
                    model.setValueAt("Locked",i,3);
                }
            }
        }
    }
}

class StatusCellRenderer extends javax.swing.table.DefaultTableCellRenderer {

    @Override
    public Component getTableCellRendererComponent(
            JTable table, Object value, boolean isSelected,
            boolean hasFocus, int row, int column) {

        Component c = super.getTableCellRendererComponent(
                table, value, isSelected, hasFocus, row, column);

        if(value.toString().equals("Unlocked")){
            c.setForeground(new Color(0,150,0));
        } else {
            c.setForeground(Color.RED);
        }

        return c;
    }
}