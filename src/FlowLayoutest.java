import javax.swing.*;
import java.awt.*;
public class FlowLayoutest extends JFrame {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Flowlayout");
        frame.setLayout(new BorderLayout());
        frame.setSize(500, 500);
        frame.setDefaultCloseOperation(EXIT_ON_CLOSE);
        JPanel panel = new JPanel(new FlowLayout());
        for (int i = 0; i < 100; i++) {
            panel.add(new JButton(String.valueOf(i)));
        }




        panel.add(new JButton("q"));

        panel.setPreferredSize(new Dimension(100, 100));
        panel.setBackground(Color.yellow);
        frame.add(panel, BorderLayout.CENTER);
        frame.setVisible(true);
    }

}
