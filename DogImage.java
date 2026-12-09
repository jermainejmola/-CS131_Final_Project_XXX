package Dog;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.AffineTransform;

public class DogImage extends JPanel implements AnimatedObject {

    private double rotationAngle = 0;
    private Image dog;

    public DogImage() {
        setBackground(Color.WHITE);

        java.net.URL imageURL = getClass().getResource("/dog.png");

        if (imageURL != null) {
            dog = new ImageIcon(imageURL).getImage();
        }
    }

    @Override
    public void rotate() {
        rotationAngle += 5;

        if (rotationAngle >= 360) {
            rotationAngle = 0;
        }

        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g.create();

        int centerX = getWidth() / 2;
        int centerY = getHeight() / 2;

        AffineTransform oldTransform = g2.getTransform();

        g2.rotate(Math.toRadians(rotationAngle), centerX, centerY);

        if (dog != null) {
            g2.drawImage(dog, centerX - 110, centerY - 110,
                    220, 220, this);
        } else {
            g2.setColor(new Color(160, 100, 55));
            g2.fillOval(centerX - 65, centerY - 65, 130, 110);

            g2.setColor(new Color(120, 70, 40));
            g2.fillOval(centerX - 70, centerY - 60, 40, 75);
            g2.fillOval(centerX + 30, centerY - 60, 40, 75);

            g2.setColor(Color.WHITE);
            g2.fillOval(centerX - 35, centerY - 20, 20, 20);
            g2.fillOval(centerX + 15, centerY - 20, 20, 20);

            g2.setColor(Color.BLACK);
            g2.fillOval(centerX - 27, centerY - 13, 8, 8);
            g2.fillOval(centerX + 23, centerY - 13, 8, 8);
            g2.fillOval(centerX - 10, centerY + 15, 20, 15);
        }

        g2.setTransform(oldTransform);
        g2.dispose();
    }
}