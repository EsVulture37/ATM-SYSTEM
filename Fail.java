package atm;

import java.awt.Font;

import javax.swing.JFrame;
import javax.swing.JLabel;

public class Fail {
    public void failView(String msg) {
        Commons commons = new Commons();
        JFrame frame = (JFrame) commons.Frame();

        JLabel label = new JLabel(msg);
        label.setBounds(0, 250, 575, 50);
        label.setHorizontalAlignment(JLabel.CENTER);
        label.setFont(new Font("Rockwell", Font.BOLD, 25));
        frame.add(label);

        // BACK BUTTON (dummy id = 0, goes to login or home)
        commons.addBackButton(frame, 0);

        frame.setVisible(true);
    }
}