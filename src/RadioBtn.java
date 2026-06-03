import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RadioBtn {
    static void main(String[] args) {


    JFrame frame = new JFrame("CheckBOXXXXX");
        frame.setLayout(new GridLayout(2,1));
        frame.setSize(370, 150);
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        JPanel pane = new JPanel();
        frame.add(pane);
        JLabel label = new JLabel("  juss select");
        JRadioButton radio1 = new JRadioButton("i'm bad");
        JRadioButton radio2 = new JRadioButton("i'm good");
        JRadioButton radio3 = new JRadioButton("i'm black");
        pane.add(radio1);
        pane.add(radio2);
        pane.add(radio3);
        frame.add(pane);
        ButtonGroup grp = new ButtonGroup();
        grp.add(radio1);
        grp.add(radio2);
        grp.add(radio3);

        radio1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                label.setText("  It mean you are bad, than i'm your dad");
            }
        });
        radio2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                label.setText("   It mean you are bad (in Black Slang) So i'm your dad");
            }
        });
        radio3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                label.setText("   I know you are nigga, select from another two");
            }
        });
        frame.add(label);


        frame.setVisible(true);
    }
}