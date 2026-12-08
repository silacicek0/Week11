package week11;

import javax.swing.*;
import java.awt.*;

class TrafficLightPanel extends JPanel {

    int active = 0;
    int seconds = 0;
    Timer timer;

    public TrafficLightPanel() {

        timer = new Timer(1000, e -> {
            seconds++;

            if (active == 0 && seconds == 10) {
                active = 1;
                seconds = 0;
            } else if (active == 1 && seconds == 3) {
                active = 2;
                seconds = 0;
            } else if (active == 2 && seconds == 7) {
                active = 0;
                seconds = 0;
            }
            repaint();
        });
        timer.start();
    }

    public void restart() {
        active = 0;
        seconds = 0;
        timer.restart();
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setColor(Color.DARK_GRAY);
        g.fillRoundRect(60, 20, 100, 280, 30, 30);

        if (active == 0) {
            g.setColor(Color.RED);
        } else {
            g.setColor(Color.RED.darker().darker());
        }
        g.fillOval(70, 30, 80, 80);

        if (active == 1) {
            g.setColor(Color.YELLOW);
        } else {
            g.setColor(Color.YELLOW.darker().darker());
        }
        g.fillOval(70, 120, 80, 80);

        if (active == 2) {
            g.setColor(Color.GREEN);
        } else {
            g.setColor(Color.GREEN.darker().darker());
        }
        g.fillOval(70, 210, 80, 80);

        String name;
        int total;
        if (active == 0) {
            name = "RED";
            total = 10;
        } else if (active == 1) {
            name = "YELLOW";
            total = 3;
        } else {
            name = "GREEN";
            total = 7;
        }
        int remaining = total - seconds;

        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString(name + " (" + remaining + "s)", 55, 330);
    }
}

public class TrafficLight {

    public static void main(String[] args) {
        JFrame frame = new JFrame("Traffic Light Controller");
        TrafficLightPanel panel = new TrafficLightPanel();
        JButton restartButton = new JButton("Restart");

        restartButton.addActionListener(e -> panel.restart());

        frame.setLayout(new BorderLayout());
        frame.add(panel, BorderLayout.CENTER);
        frame.add(restartButton, BorderLayout.SOUTH);

        frame.setSize(240, 450);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
