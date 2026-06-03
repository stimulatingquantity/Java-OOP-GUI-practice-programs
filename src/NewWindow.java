import javax.swing.*;

public class NewWindow extends JFrame {
    NewWindow(String str){
        setTitle(str);
        setSize(400, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);

    }
}

