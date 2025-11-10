package atm;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.util.Random;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

public class AddUser {
    JTextField pinField, atmField;
    Random random = new Random();

    public void addView() throws SQLException {
        Commons commons = new Commons();
        JFrame frame = (JFrame) commons.Frame();
        Font txt = new Font("", Font.BOLD, 20);
        SQLManage manage = new SQLManage();
        Success success = new Success();

        // Name
        JLabel name = new JLabel("Name : ");
        name.setBounds(50, 200, 100, 30);
        name.setFont(txt);
        JTextField nameField = new JTextField();
        nameField.setBounds(150, 200, 350, 35);
        nameField.setFont(txt);
        frame.add(name); frame.add(nameField);

        // Balance
        JLabel bal = new JLabel("Balance : ");
        bal.setBounds(50, 260, 100, 30);
        bal.setFont(txt);
        JTextField balField = new JTextField();
        balField.setBounds(150, 260, 350, 35);
        balField.setFont(txt);
        frame.add(bal); frame.add(balField);

        // Generate Card & PIN
        String card = String.format("%016d", random.nextLong(1000000000000000L));
        String pin = String.format("%04d", random.nextInt(10000));
        JLabel cardLabel = new JLabel("Card: " + card);
        cardLabel.setBounds(50, 320, 500, 30);
        cardLabel.setFont(txt);
        JLabel pinLabel = new JLabel("PIN: " + pin);
        pinLabel.setBounds(50, 360, 500, 30);
        pinLabel.setFont(txt);
        frame.add(cardLabel); frame.add(pinLabel);

        JButton add = new JButton("ADD USER");
        add.setBounds(150, 420, 300, 50);
        add.setFont(new Font("Rockwell", Font.BOLD, 25));
        frame.add(add);
        add.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    manage.addUser(card, pin, nameField.getText(), Integer.parseInt(balField.getText()));
                } catch (NumberFormatException e1) {
                    // TODO Auto-generated catch block
                    e1.printStackTrace();
                } catch (SQLException e1) {
                    // TODO Auto-generated catch block
                    e1.printStackTrace();
                }
                success.successView(0); // 0 = admin context
                frame.dispose();
            }
        });

        // BACK BUTTON (goes to Admin home)
        commons.addBackButton(frame, 0); // 0 = dummy, will go to Admin via Home

        frame.setVisible(true);
    }
}