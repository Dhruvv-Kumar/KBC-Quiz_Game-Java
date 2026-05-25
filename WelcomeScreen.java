package kbc;

import java.awt.*;
import java.awt.event.*;

public class WelcomeScreen extends Frame implements ActionListener {

    TextField nameField;
    Button start;

    public WelcomeScreen() {

        setTitle("KBC Quiz");
        setSize(400, 250);
        setLayout(null);
        setResizable(false);
        setBackground(new Color(48, 25, 52));

        Label l1 = new Label("Enter Player Name");
        l1.setBounds(120, 70, 160, 30);
        l1.setForeground(Color.WHITE);
        add(l1);

        nameField = new TextField();
        nameField.setBounds(100, 110, 200, 25);
        add(nameField);

        start = new Button("START");
        start.setBounds(160, 150, 80, 30);
        start.addActionListener(this);
        add(start);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String name = nameField.getText().trim();
        if (name.length() == 0) return;

        dispose();
        new QuizScreen(name);
    }
}