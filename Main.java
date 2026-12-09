package Dog;

import javax.swing.*;
import java.awt.*;

public class Main {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Spinning Dog");
        frame.setSize(500, 450);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        DogImage dog = new DogImage();

        AnimationList animations = new AnimationList();
        animations.addObject(dog);

        JButton startButton = new JButton("Start Spin");
        JButton stopButton = new JButton("Stop Spin");

        JPanel buttonPanel = new JPanel();

        buttonPanel.add(startButton);
        buttonPanel.add(stopButton);

        Timer timer = new Timer(30, e -> {
            animations.rotateAll();
        });

        startButton.addActionListener(e -> {
            timer.start();
        });

        stopButton.addActionListener(e -> {
            timer.stop();
        });

        frame.add(dog, BorderLayout.CENTER);
        frame.add(buttonPanel, BorderLayout.SOUTH);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}