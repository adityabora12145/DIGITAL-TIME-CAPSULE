package com.timecapsule.gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

import com.timecapsule.dao.AccessLogDAO;
import com.timecapsule.model.AccessLog;
import com.timecapsule.model.Capsule;
import com.timecapsule.service.CapsuleService;

import java.util.List;

public class LogsViewerFrame extends JFrame {

    private DefaultTableModel model;

    public LogsViewerFrame() {

        setTitle("Access Logs");
        setSize(700,400);
        setLocationRelativeTo(null);

        initUI();
    }

    private void initUI(){

        setLayout(new BorderLayout());

        JPanel top = new JPanel();

        JLabel label = new JLabel("Filter by Capsule:");
        JComboBox<String> comboBox = new JComboBox<>();

        comboBox.addItem("All");

        for(Capsule c : CapsuleService.getCapsules()){
            comboBox.addItem(c.getId() + " - " + c.getTitle());
        }

        top.add(label);
        top.add(comboBox);

        add(top, BorderLayout.NORTH);

        String[] columns = {"ID","Capsule ID","Time","Status"};
        model = new DefaultTableModel(columns,0);

        JTable table = new JTable(model);
        table.getColumnModel().getColumn(3).setCellRenderer(new LogStatusRenderer());

        add(new JScrollPane(table), BorderLayout.CENTER);

        loadAllLogs();

        comboBox.addActionListener(e -> {

            String selected = (String) comboBox.getSelectedItem();

            model.setRowCount(0);

            if(selected.equals("All")){
                loadAllLogs();
            } else {

                int capsuleId = Integer.parseInt(selected.split(" - ")[0]);

                List<AccessLog> logs = AccessLogDAO.getLogsByCapsule(capsuleId);

                for(AccessLog log : logs){
                    model.addRow(new Object[]{
                            log.getId(),
                            log.getCapsuleId(),
                            log.getAccessTime(),
                            log.getStatus()
                    });
                }
            }
        });
    }

    private void loadAllLogs(){

        List<AccessLog> logs = AccessLogDAO.getAllLogs();

        for(AccessLog log : logs){
            model.addRow(new Object[]{
                    log.getId(),
                    log.getCapsuleId(),
                    log.getAccessTime(),
                    log.getStatus()
            });
        }
    }
}

class LogStatusRenderer extends javax.swing.table.DefaultTableCellRenderer {

    @Override
    public Component getTableCellRendererComponent(
            JTable table, Object value, boolean isSelected,
            boolean hasFocus, int row, int column) {

        Component c = super.getTableCellRendererComponent(
                table, value, isSelected, hasFocus, row, column);

        String status = value.toString();

        if(status.equals("SUCCESS")){
            c.setForeground(new Color(0,150,0));
        } else if(status.equals("DELETED")){
            c.setForeground(Color.ORANGE);
        } else {
            c.setForeground(Color.RED);
        }

        return c;
    }
}