package com.company;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;

public class View {
    private Controller controller;
    private JLabel imageLabel;
    private JFrame frame;
    private View2 view2;

    public void create(int width, int height) {
        frame = new JFrame("snake");
        frame.setSize(width, height);
        frame.setUndecorated(true);
        frame.setLocationRelativeTo(null);
        System.out.println(frame);
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.getContentPane().setBackground(new Color(30, 30, 40));
        frame.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                controller.handleKeyPress(e.getKeyCode());
            }
        });
        frame.setLayout(null);

        imageLabel = new JLabel();
        imageLabel.setBounds(0, 0, width, height);
        frame.add(imageLabel);

        frame.setVisible(true);
    }

    public void setImageLabel(BufferedImage image) {
        imageLabel.setIcon(new ImageIcon(image));
    }

    public void gameOver() {
        frame.dispose();
        view2.create();
    }

    public void setController(Controller controller) {
        this.controller = controller;
    }

    public void setView2(View2 view2) {
        this.view2 = view2;
    }
}
