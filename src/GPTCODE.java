import javax.swing.*;
import java.awt.*;

public class GPTCODE {
    public static void main(String[] args) {

        JFrame frame = new JFrame("Login Screen");
        frame.setSize(350, 250);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        // Username
        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(30, 30, 80, 25);
        frame.add(userLabel);

        JTextField userField = new JTextField();
        userField.setBounds(120, 30, 150, 25);
        frame.add(userField);

        // Password
        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(30, 70, 80, 25);
        frame.add(passLabel);

        JPasswordField passField = new JPasswordField();
        passField.setBounds(120, 70, 150, 25);
        frame.add(passField);

        // Buttons (no functionality)
        JButton loginBtn = new JButton("Login");
        loginBtn.setBounds(50, 130, 100, 30);
        frame.add(loginBtn);

        JButton registerBtn = new JButton("Register");
        registerBtn.setBounds(170, 130, 100, 30);
        frame.add(registerBtn);

        frame.setVisible(true);
    }
}