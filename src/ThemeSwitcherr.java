import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ThemeSwitcherr {
    // Added 'public' so the program can run
    public static void main(String[] args) {
        Jframe_making frame = new Jframe_making("Switch the Theme");

        // Initial setup
        frame.getContentPane().setBackground(new Color(12, 23, 42));
        frame.setLayout(new GridLayout(3, 1)); // Changed to 3 rows for 3 components

        JLabel label1 = new JLabel("Select the theme", SwingConstants.CENTER); // Centered text
        JButton btn1 = new JButton("Light mode");
        JButton btn2 = new JButton("Dark mode");

        frame.add(label1);
        frame.add(btn1);
        frame.add(btn2);

        btn1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.getContentPane().setBackground(Color.yellow);
                label1.setText("Good Morning!"); // Update text
            }
        });

        btn2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.getContentPane().setBackground(Color.lightGray);
                label1.setText("Good Night!"); // Update text
            }
        });

        frame.setVisible(true);
    }
}