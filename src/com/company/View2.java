package com.company;

import javax.swing.*;
import java.awt.*;

public class View2 {
    private Controller controller;
    private JFrame frame;

    public void create() {
        frame = new JFrame();
        frame.setSize(1000, 500);
        frame.setLocationRelativeTo(null);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.getContentPane().setBackground(new Color(30, 30, 40));

        JLabel textGameOver = new JLabel("GAME OVER", SwingConstants.CENTER);
        textGameOver.setFont(new Font("Consolas", Font.BOLD, 80));
        textGameOver.setForeground(new Color(255, 60, 60));
        textGameOver.setBounds(0, 50, 1000, 100);
        frame.add(textGameOver);

        JLabel scoreLabel = new JLabel("Score: " + controller.getScore() + " | High Score: " + controller.getHighScore(), SwingConstants.CENTER);
        scoreLabel.setFont(new Font("Consolas", Font.PLAIN, 40));
        scoreLabel.setForeground(Color.WHITE);
        scoreLabel.setBounds(0, 170, 1000, 50);
        frame.add(scoreLabel);

        JButton tryAgainButton = new JButton("TRY AGAIN");
        tryAgainButton.setFont(new Font("Consolas", Font.BOLD, 30));
        tryAgainButton.setBackground(new Color(0, 200, 100));
        tryAgainButton.setForeground(Color.WHITE);
        tryAgainButton.setFocusPainted(false);
        tryAgainButton.setBounds(380, 270, 240, 80);
        tryAgainButton.setBorder(BorderFactory.createEmptyBorder());
        tryAgainButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        tryAgainButton.addActionListener(e -> exit());
        frame.add(tryAgainButton);

        frame.setVisible(true);
    }

    public void setController(Controller controller) {
        this.controller = controller;
    }

    private void exit() {
        frame.dispose();
        controller.start();
    }
}
