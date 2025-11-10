// File: Pin.java
package atm;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.text.AbstractDocument;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;

public class Pin {
    private int attempts = 0;
    private static final int MAX_ATTEMPTS = 3;

    public void pinView(String cardNum) {
        Commons common = new Commons();
        JFrame frame = (JFrame) common.Frame();
        Font txt = new Font("", Font.BOLD, 15);

        // Title
        JLabel pswd = new JLabel("ENTER YOUR PIN");
        pswd.setBounds(50, 270, 250, 20);
        pswd.setFont(txt);

        // PIN Field - Limit to 4 digits
        JPasswordField pswdField = new JPasswordField();
        pswdField.setBounds(50, 300, 500, 35);
        pswdField.setFont(txt);
        ((AbstractDocument) pswdField.getDocument()).setDocumentFilter(new DocumentFilter() {
            @Override
            public void replace(FilterBypass fb, int offset, int length, String text, AttributeSet attrs) throws BadLocationException {
                String current = fb.getDocument().getText(0, fb.getDocument().getLength());
                String newText = current.substring(0, offset) + text + current.substring(offset + length);
                if (newText.length() <= 4 && text.matches("\\d*")) {
                    super.replace(fb, offset, length, text, attrs);
                }
            }

            @Override
            public void insertString(FilterBypass fb, int offset, String string, AttributeSet attr) throws BadLocationException {
                if ((fb.getDocument().getLength() + string.length()) <= 4 && string.matches("\\d*")) {
                    super.insertString(fb, offset, string, attr);
                }
            }
        });

        frame.add(pswd);
        frame.add(pswdField);

        // Continue Button
        JButton cont = new JButton("CONTINUE");  // Fixed typo
        cont.setBounds(200, 400, 200, 50);
        cont.setFont(new Font("Rockwell", Font.BOLD, 25));
        frame.add(cont);

        cont.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String enteredPin = new String(pswdField.getPassword()).trim();
                String enteredCard = cardNum.trim();

                System.out.println("Login Attempt #" + (attempts + 1) + ": Card=" + enteredCard + ", PIN=" + enteredPin);

                if (enteredPin.length() != 4) {
                    Fail fail = new Fail();
                    fail.failView("PIN MUST BE 4 DIGITS!");
                    return;
                }

                if (attempts >= MAX_ATTEMPTS) {
                    Fail fail = new Fail();
                    fail.failView("MAX ATTEMPTS EXCEEDED! CARD BLOCKED.");
                    frame.dispose();
                    return;
                }

                try {
                    SQLManage man = new SQLManage();
                    ResultSet rst = man.check(enteredCard, enteredPin);

                    if (rst.next()) {
                        attempts = 0; // Reset on success
                        String dbCard = rst.getString("card");

                        if ("admin".equals(dbCard)) {
                            System.out.println("Admin login successful!");
                            new Admin().adminView();
                        } else {
                            int userId = rst.getInt("id");
                            System.out.println("User login successful: ID=" + userId);
                            new Home().homeView(userId);
                        }
                        frame.dispose();
                    } else {
                        attempts++;
                        System.out.println("Wrong PIN. Attempts left: " + (MAX_ATTEMPTS - attempts));
                        Fail fail = new Fail();
                        fail.failView("WRONG PIN! ATTEMPT " + attempts + "/" + MAX_ATTEMPTS);
                        pswdField.setText("");
                    }
                } catch (SQLException ex) {
                    ex.printStackTrace();
                    Fail fail = new Fail();
                    fail.failView("DB ERROR: " + ex.getMessage());
                }
            }
        });

        frame.setVisible(true);
    }
}