import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

// New window class
class NewwWindow extends JFrame {
    NewwWindow(String title, int width, int height){
        super(title);
        this.setSize(width, height);
        this.setLayout(null);
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setVisible(true);
    }
}

// Main window
class Framee extends JFrame implements ActionListener {

    JButton btn;

    // initial size
    int width = 300;
    int height = 300;

    Framee(){
        this.setSize(420, 420);
        this.setLayout(null);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setTitle("Main Window");

        btn = new JButton("Open New Window");
        btn.setBounds(120, 150, 180, 30);

        this.add(btn);

        // attach listener
        btn.addActionListener(this);

        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if(e.getSource() == btn){

            // increase size each time
            width += 10;
            height += 15;

            // create new window with updated size
            new NewwWindow("New Window", width, height);
        }
    }
}

// Main class
public class NayWindow {
    public static void main(String[] args) {
        new Framee();
    }
}