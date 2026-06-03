import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ActionListen_ {

    public static void main(String[] args) {
        Jframe_making frame = new Jframe_making("Action Listener");
        JButton btn = new JButton("click me ");


        btn.setBounds(200, 200, 100, 50);
        frame.add(btn);
        btn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("button Clicked");
            }
        });
        frame.setVisible(true);
    }
}
