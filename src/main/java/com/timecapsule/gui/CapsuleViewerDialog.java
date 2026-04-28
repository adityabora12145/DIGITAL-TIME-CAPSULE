package com.timecapsule.gui;

import javax.swing.*;
import java.awt.*;
import com.timecapsule.model.Capsule;

public class CapsuleViewerDialog extends JDialog {

    public CapsuleViewerDialog(JFrame parent, Capsule capsule){

        super(parent,"Capsule Message",true);

        setSize(400,300);
        setLocationRelativeTo(parent);

        initUI(capsule);
    }

    private void initUI(Capsule capsule){

        setLayout(new BorderLayout(10,10));

        JLabel title = new JLabel(capsule.getTitle(),JLabel.CENTER);
        title.setFont(new Font("Arial",Font.BOLD,20));

        JTextArea messageArea = new JTextArea(capsule.getMessage());
        messageArea.setEditable(false);
        messageArea.setLineWrap(true);
        messageArea.setWrapStyleWord(true);

        JScrollPane scroll = new JScrollPane(messageArea);

        JButton openFileBtn = new JButton("Open File");
        JButton closeBtn = new JButton("Close");

        openFileBtn.addActionListener(e -> {
            try {
                if(capsule.getFilePath() != null){

                    java.io.File file = new java.io.File(capsule.getFilePath());

                    if(!file.exists()){
                        JOptionPane.showMessageDialog(this,"File not found!");
                        return;
                    }

                    Desktop.getDesktop().open(file);

                } else {
                    JOptionPane.showMessageDialog(this,"No file attached");
                }
            } catch (Exception ex){
                JOptionPane.showMessageDialog(this,"Cannot open file");
            }
        });

        closeBtn.addActionListener(e -> dispose());

        JPanel bottom = new JPanel();
        bottom.add(openFileBtn);
        bottom.add(closeBtn);

        add(title,BorderLayout.NORTH);
        add(scroll,BorderLayout.CENTER);
        add(bottom,BorderLayout.SOUTH);
    }
}