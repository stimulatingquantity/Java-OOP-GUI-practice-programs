import javax.swing.*;
import java.awt.*;

import static java.awt.AWTEventMulticaster.add;

public class BorderLayoutTest {
    public static void main(String[] args) {
        JFrame frame = new JFrame("border Layout");
        frame.setSize(500, 500);

        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.setVisible(true);
        frame.setLayout(new BorderLayout(10, 20));

        JPanel p1 = new JPanel();
        JPanel p2 = new JPanel();
        JPanel p3 = new JPanel();
        JPanel p4 = new JPanel();
        JPanel p5 = new JPanel();

        p1.setBackground(Color.cyan);
        p2.setBackground(Color.black);
        p3.setBackground(Color.blue);
        p4.setBackground(Color.green);
        p5.setBackground(Color.yellow);

        p1.setPreferredSize(new Dimension(100, 100));
        p2.setPreferredSize(new Dimension(100, 100));
        p3.setPreferredSize(new Dimension(100, 100));
        p4.setPreferredSize(new Dimension(100, 100));
        p5.setPreferredSize(new Dimension(100, 100));

        frame.add(p1, BorderLayout.NORTH);
        frame.add(p2, BorderLayout.SOUTH);
        frame.add(p3, BorderLayout.EAST);
        frame.add(p4, BorderLayout.WEST);
        frame.add(p5, BorderLayout.CENTER);

    }
}
