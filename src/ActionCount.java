import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ActionCount {
    public static void main(String[] args) {

        Jframe_making frame = new Jframe_making("Count when actioned");
        JLabel label = new JLabel("0");
        label.setBounds(330, 200, 30, 50);
        JButton btn = new JButton("Allah Hu Akbar");
        btn.setFocusPainted(false);
        JLabel label2 = new JLabel("Tasbeeh Counter");
        label2.setBackground(Color.cyan);
        label2.setOpaque(true);
        label2.setForeground(new Color(0x123456));
        label2.setFont(new Font("Serif", Font.BOLD, 20));
        label2.setBounds(190, 100, 200, 100);
        btn.setBounds(150, 200, 140, 30);
        frame.add(btn);
        frame.add(label);
        frame.add(label2);



        btn.addActionListener(new ActionListener() {
            final int[] num ={0};

            @Override
            public void actionPerformed(ActionEvent e) {

                num[0]++;
                label.setText(String.valueOf(num[0]));
            }
        });
        frame.setVisible(true);
    }
}
