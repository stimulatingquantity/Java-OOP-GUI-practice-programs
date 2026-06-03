import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class ComboBoxing extends JFrame implements ActionListener {
    JLabel label;
    JComboBox check;
    ComboBoxing(){
        this.setSize(300,300);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setLayout(new FlowLayout());

        label = new JLabel("");
        String[] str = {"hello", "hi", "hey", "nigga"};
        check = new JComboBox(str);
        this.add(check);
        label.setText("yoooo");

        check.addActionListener(this);
        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==check){
            if(check.getSelectedItem() == "hello"){
                System.out.println("hello ");
                this.add(label);
                this.setVisible(true);
            }
        }
    }

    static void main(String[] args) {
        new ComboBoxing();
    }
}
