package atm;

import java.awt.Font;
import java.sql.SQLException;

import javax.swing.JFrame;
import javax.swing.JLabel;

public class Success {
    public void successView(int id) {
        Commons commons = new Commons();
        JFrame frame = (JFrame) commons.Frame();

        JLabel label = new JLabel("TRANSACTION SUCCESSFUL!!!");
        label.setBounds(0, 250, 575, 50);
        label.setHorizontalAlignment(JLabel.CENTER);
        label.setFont(new Font("Rockwell", Font.BOLD, 30));
        frame.add(label);

        // BACK BUTTON
        commons.addBackButton(frame, id);

        frame.setVisible(true);
    }
}