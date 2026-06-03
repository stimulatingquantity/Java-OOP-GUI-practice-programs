import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TheMenu extends JFrame implements ActionListener {
    public TheMenu() {
        this.setSize(600, 600);
        this.setLayout(new FlowLayout());




        JMenuBar menu = new JMenuBar();

        JMenu fileMenu = new JMenu("File");
        JMenu loadMenu = new JMenu("Load");
        JMenu infoMenu = new JMenu("Info");

// Add the Menus to the MenuBar
        menu.add(fileMenu);
        menu.add(loadMenu);
        menu.add(infoMenu);

        JMenuItem savefile = new JMenuItem("Save");
        JMenuItem exitfile = new JMenuItem("Exit");

        fileMenu.add(savefile);
        fileMenu.add(exitfile);

        this.setJMenuBar(menu);
        this.setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent e) {

    }

    public static void main(String[] args) {
     new TheMenu();
    }
}
