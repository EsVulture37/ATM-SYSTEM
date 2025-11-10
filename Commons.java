package atm;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.SQLException;

public class Commons {

    // Creates a standard JFrame with "ATM" title
    public JFrame Frame() {
        JFrame frame = new JFrame();
        frame.setSize(575, 600);
        frame.setLayout(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.getContentPane().setBackground(new Color(173, 216, 230)); // Light blue

        // LARGE "ATM" TEXT
        JLabel atmLabel = new JLabel("ATM");
        atmLabel.setBounds(0, 50, 575, 100);
        atmLabel.setHorizontalAlignment(JLabel.CENTER);
        atmLabel.setFont(new Font("Rockwell", Font.BOLD, 80));
        atmLabel.setForeground(new Color(0, 51, 102)); // Dark blue
        frame.add(atmLabel);

        // SUBTITLE: MANAGEMENT SYSTEM
        JLabel subLabel = new JLabel("MANAGEMENT SYSTEM");
        subLabel.setBounds(0, 140, 575, 40);
        subLabel.setHorizontalAlignment(JLabel.CENTER);
        subLabel.setFont(new Font("Rockwell", Font.BOLD, 20));
        subLabel.setForeground(new Color(0, 51, 102));
        frame.add(subLabel);

        return frame;
    }

    // REUSABLE BACK BUTTON WITH HOVER
    public void addBackButton(JFrame frame, int userId) {
        JLabel back = new JLabel("BACK");
        back.setBounds(250, 470, 100, 40);
        back.setHorizontalAlignment(JLabel.CENTER);
        back.setFont(new Font("Rockwell", Font.BOLD, 20));
        back.setOpaque(true);
        back.setBackground(new Color(100, 150, 255));
        back.setForeground(Color.WHITE);

        back.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                back.setBackground(new Color(70, 120, 255));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                back.setBackground(new Color(100, 150, 255));
            }

            @Override
            public void mousePressed(MouseEvent e) {
                try {
                    if (userId == 0) {
                        new Login().loginView();
                    } else {
                        new Home().homeView(userId);
                    }
                    frame.dispose();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
        });

        frame.add(back);
    }
}