import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ThemeSwitcher {
    static void main(String[] args) {
        Jframe_making frame = new Jframe_making("Switch the Theme");
        frame.setBackground(Color.blue);
        frame.getContentPane().setBackground(new Color(12, 23,42));
        frame.setLayout(new GridLayout(4, 1));;
        JLabel label1 = new JLabel("Select the theme");
        JButton btn1 = new JButton("Light mode");
        JButton btn2 = new JButton("Dark mode");
        frame.add(label1);
        frame.add(btn1);
        frame.add(btn2);
        btn1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            frame.getContentPane().setBackground(Color.yellow);
                label1.setText("              Good Morning Nigga");
            }
        });
        btn2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.getContentPane().setBackground(Color.darkGray);
                label1.setText("              Good Night bhaaaaaaaaaa");
            }
        });


        frame.setVisible(true);
    }
}
