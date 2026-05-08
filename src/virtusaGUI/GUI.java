package virtusaGUI;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GUI {
    public static void main(String[] args) {

        JFrame frame = new JFrame("Password Validator");
        JLabel label = new JLabel("Enter Password:");
        JPasswordField passwordField = new JPasswordField(15);
        JButton button = new JButton("Validate");

        label.setBounds(20,20, 120, 30);
        passwordField.setBounds(140, 20, 150, 30);
        button.setBounds(100, 70, 100, 30);

        frame.add(label);
        frame.add(passwordField);
        frame.add(button);

        frame.setSize(350, 180);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        
        ActionListener clickHandler = new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                String password = new String(passwordField.getPassword());

                boolean hasDigit = false;
                boolean hasUpper = false;
                boolean validity = true;

                int size = password.length();

                for (int i = 0; i < size; i++) {
                    char c = password.charAt(i);

                    if (Character.isDigit(c)) {
                        hasDigit = true;
                    }

                    if (Character.isUpperCase(c)) {
                        hasUpper = true;
                    }

                    if (hasDigit && hasUpper) {
                        break;
                    }
                }

                String message = "";

                if (!hasDigit) {
                    message += "Must contain a digit\n";
                    validity = false;
                }

                if (!hasUpper) {
                    message += "Must contain an uppercase letter\n";
                    validity = false;
                }

                if (size < 8) {
                    message += "Must be at least 8 characters long\n";
                    validity = false;
                }

                if (validity) {
                    JOptionPane.showMessageDialog(frame, "Valid Password!");
                } else {
                    JOptionPane.showMessageDialog(frame, message);
                }
            }
        };
        
        button.addActionListener(clickHandler);
    }
}

