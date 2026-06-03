import javax.swing.*;
import java.awt.*;

public class GridLayoutTest {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Gridlayout" );
        frame.setIconImage(new ImageIcon("techhh.png").getImage());
        frame.setLayout(new GridLayout(3, 2, 10, 30));
        frame.setSize(350, 350);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        JLabel L1 = new JLabel("     enter username");
        JTextField T1 = new JTextField(25);
        JLabel L2 = new JLabel("     enter your password");
        JPasswordField P2 = new JPasswordField(20);
        JButton B1 = new JButton("Login");
        JButton B2 = new JButton("Register");

        frame.add(L1);
        frame.add(T1);
        frame.add(L2);
        frame.add(P2);
        frame.add(B1);
        frame.add(B2);
        frame.setVisible(true);







    }
}
