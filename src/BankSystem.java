import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class InvalidAmountException extends Exception{
    InvalidAmountException(String str){
        super(str);
        System.out.println(str);
    }
}
interface Transaction{
    void process(double amount) throws InvalidAmountException;
}
abstract class  Account{
    double balance;
    Account(double balance){
        this.balance = balance;
    }
}
class SavingAccount extends Account implements Transaction{
        SavingAccount(double initialBalance){
            super(initialBalance);
        }
        @Override
        public void process(double amount) throws InvalidAmountException{
                 if (amount <= 0){
                   throw new InvalidAmountException("Enter correct amount"); }

            balance = balance + amount;

        }}

public class BankSystem {
    public static void main(String[] args) {


        Jframe_making frame = new Jframe_making("Bank System");
        frame.setLayout(new BorderLayout(10, 10));
        JTextField text1 = new JTextField("Enter your amount to deposit into you saving account");
        frame.add(text1, BorderLayout.NORTH);

        JButton btn = new JButton("Deposit");
        frame.add(btn, BorderLayout.CENTER);
        JLabel label = new JLabel("Current Balance");
        frame.add(label, BorderLayout.SOUTH);
        SavingAccount obj = new SavingAccount(0);
        btn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                //double value = Double.parseDouble(text1.getText());
                try {
                    double value = Double.parseDouble(text1.getText());
                    obj.process(value);
                } catch (NumberFormatException nfe) {
                    JOptionPane.showMessageDialog(frame, "Error: Please enter a valid number!");
                } catch (InvalidAmountException ex) {
                    // CORRECT JOptionPane usage:
                    JOptionPane.showMessageDialog(frame, ex.getMessage());
                } finally {
                    label.setText("Current Balance: " + obj.balance);
                }
            }
        });
        frame.setVisible(true);
    }
}