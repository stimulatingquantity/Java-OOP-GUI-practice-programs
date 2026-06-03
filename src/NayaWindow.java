import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class Frame extends JFrame implements ActionListener {

    JButton btn;
    Frame(){
        this.setSize(420, 420);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setLayout(null);
        this.setTitle("new window soon");
        btn = new JButton("New Window");
        btn.setBounds(120, 170, 150, 25);
        this.add(btn);
        btn.addActionListener(this);
        this.setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent e) {
    if(e.getSource()==btn){
        Jframe_making frame2 = new Jframe_making("This is new window");
    }
    }
}
public class NayaWindow {
    public static void main(String[] args) {


    Frame frame = new Frame();
    }
}