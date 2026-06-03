import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CheckThaBox {
    public static void main(String[] args) {
        JFrame frame = new JFrame("CheckBOXXXXX");
        frame.setLayout(new GridLayout(2,1));
        frame.setSize(300, 150);
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        JPanel panel = new JPanel();
        JCheckBox box = new JCheckBox();
        box.setFocusPainted(false);
        box.setText("i'm not nigga");
        box.setFont(new Font("Roman Times", Font.BOLD, 20));
        JButton btn = new JButton("Submit");
        JLabel label = new JLabel("        Submit who you are nigga");
        label.setFont(new Font("serif", Font.ITALIC, 18));
        panel.add(btn);
        panel.add(box);
        frame.add(panel);
        frame.add(label);
        box.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(box.isSelected()){
                    System.out.println("not nigga");
                } else {
                    System.out.println("nigga");
                }
            }
        });
        btn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
               if( box.isSelected()){
                   label.setText("          Why you are Gay???");
               }
               else {
                   label.setText("     Wht are you so NiiiigGopGopGop");
               }
            }
        });


        frame.setVisible(true);
    }
}
