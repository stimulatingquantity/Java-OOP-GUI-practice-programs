import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class AmountException extends Exception{
    AmountException(String str){
        super(str);
    }
}

class Wallet{
    double balance;

    public Wallet(double balance) throws AmountException{
        this.balance = balance;
        if (balance < 100){
            throw new AmountException("your balance is very less to make an order");
        }
    }
}
abstract class Order{
    abstract void calculateBill(double amount);
}

class DineIn extends Order{
    public DineIn(double amount){
        calculateBill(amount);
    }
    double bill;
    @Override
    void calculateBill(double amount) {
        bill = amount + 0.05*amount;
    }
}

class TakeAway extends Order{
    public TakeAway(double amount){
        calculateBill(amount);
    }
    double bill;
    @Override
    void calculateBill(double amount) {
        bill = amount + 0.05*amount + 100;
    }
}

class Jframe extends JFrame {
    Jframe(String str) {
        super(str);
        JFrame frame = new JFrame(str);
        this.setSize(600, 600);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new BorderLayout());
        JPanel pane = new JPanel(new GridLayout(4,1));
        this.add(pane,BorderLayout.CENTER);
        JButton btn1 = new JButton("Dine IN");
        JButton btn2 = new JButton("Take away");

        JLabel label1 = new JLabel("Wellcome to our Digital Wallet Based Delivery system");
        this.add(label1, BorderLayout.NORTH);
        JTextField text1 = new JTextField("Enter your Wallet amount");

        JTextField text2 = new JTextField("Enter your amount of order");
        label1.setFont(new Font("Serif", Font.ITALIC, 22));
        pane.add(text1);
        pane.add(text2);
//        pane.add(btn1);
//        pane.add(btn2);
        this.add(btn1,BorderLayout.WEST);
        this.add(btn2,BorderLayout.EAST);
        JLabel label2 = new JLabel("Your Bill: ");
        label2.setFont(new Font("Monospaced", Font.PLAIN, 18));

        this.add(label2, BorderLayout.SOUTH);
        btn1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    double value = Double.parseDouble(text1.getText());
                Wallet wallet = new Wallet(value);
                }catch ( AmountException ae) {
                    JOptionPane.showMessageDialog(frame, ae.getMessage());
                }
                finally {
                    double value = Double.parseDouble(text2.getText());
                    DineIn dine = new DineIn(value);

                    label2.setText("your new bill is "+ dine.bill);
                }
            }
        });

        btn2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    double value = Double.parseDouble(text1.getText());
                    Wallet wallet = new Wallet(value);
                }catch ( AmountException ae) {
                    JOptionPane.showMessageDialog(frame, ae.getMessage());
                }
                finally {
                    double value = Double.parseDouble(text2.getText());
                    TakeAway take = new TakeAway(value);

                    label2.setText("your new bill is "+ take.bill);
                }
            }
        });


        setVisible(true);

    }
}
public class DigitalWalletbasedApplication {
    public static void main(String[] args) {
        Jframe frame = new Jframe("digital wallet–based food delivery system");
    }
}
