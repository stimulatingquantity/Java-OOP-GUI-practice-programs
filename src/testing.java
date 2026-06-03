import javax.swing.*;
import java.awt.*;
import java.awt.color.*;

public class testing {
    public static void main(String[] args) {
        JFrame frame = new JFrame("shitty frame");
        frame.setSize(400, 400);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.setLayout(null);
//        frame.getContentPane().setBackground(Color.DARK_GRAY);
//        JButton btn = new JButton(new ImageIcon("C:\\Users\\Dell City\\OneDrive\\Pictures\\superman.jfif"));
        JLabel label = new JLabel("suppp");
        label.setBounds(175, 125, 200, 100);
        frame.add(label);
        JButton btn = new JButton("yooooooooooo");
        btn.setBounds(100, 200, 200, 25);
        frame.add(btn);
    }
}
