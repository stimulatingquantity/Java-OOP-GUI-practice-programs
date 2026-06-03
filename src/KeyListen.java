import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class KeyListen extends JFrame implements KeyListener, MouseListener {
    ImageIcon img;
    JLabel label;
    KeyListen(){
        img = new ImageIcon("viki1.png");
        this.setSize(600, 600);
        this.setLayout(null);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);

        label = new JLabel();
        label.setBackground(Color.BLACK);
        label.setOpaque(true);
        label.setBounds(0,0, 120,120);
        this.add(label);
        this.addKeyListener(this);
        this.setFocusable(true);
        this.requestFocusInWindow();
        this.addMouseListener(this);
        this.setVisible(true);
    }

    @Override
    public void keyTyped(KeyEvent e) {
        switch (e.getKeyChar()){
            case 'a': {label.setLocation(label.getX()-10, label.getY());}
            break;
            case 'w': {label.setLocation(label.getX(), label.getY()-10);}
            break;
            case 's': {label.setLocation(label.getX(), label.getY()+10);}
            break;
            case 'd': {label.setLocation(label.getX()+10, label.getY());}
            break;
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {

    }

    @Override
    public void keyReleased(KeyEvent e) {

    }



    @Override
    public void mouseClicked(MouseEvent e) {
        System.out.println("mouse Clicked");
    }

    @Override
    public void mousePressed(MouseEvent e) {
        System.out.println("Mouse Pressed");
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        System.out.println("mouse Released");
    }

    @Override
    public void mouseEntered(MouseEvent e) {
    label.setIcon(img);
    }

    @Override
    public void mouseExited(MouseEvent e) {
        label.setText("l");
        System.out.println("mouse Exited");

    }

    public static void main(String[] args) {
        new KeyListen();
    }
}
