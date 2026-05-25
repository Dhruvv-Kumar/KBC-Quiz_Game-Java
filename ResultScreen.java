package kbc;

import java.awt.*;

public class ResultScreen extends Frame {

    public ResultScreen(String name, int score) {

        setTitle("Result");
        setSize(450, 280);
        setLayout(null);
        setResizable(false);
        setBackground(new Color(48, 25, 52));

        Label l1 = new Label("Congratulations");
        l1.setBounds(150, 70, 200, 30);
        l1.setForeground(Color.WHITE);
        l1.setFont(new Font("Arial", Font.BOLD, 16));
        add(l1);

        Label l2 = new Label(name);
        l2.setBounds(150, 100, 200, 30);
        l2.setForeground(Color.CYAN);
        add(l2);

        Label l3 = new Label("You won Rs " + score);
        l3.setBounds(130, 150, 220, 30);
        l3.setForeground(Color.YELLOW);
        l3.setFont(new Font("Arial", Font.BOLD, 15));
        add(l3);

        setVisible(true);
    }
}