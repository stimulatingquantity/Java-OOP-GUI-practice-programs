import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CalculatorGUI implements ActionListener {

    JFrame frame;
    JTextField display;

    String operator = "";
    double num1 = 0, num2 = 0;

    public CalculatorGUI() {

        frame = new JFrame("Calculator");
        frame.setSize(300, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // Display
        display = new JTextField();
        display.setFont(new Font("Arial", Font.BOLD, 20));
        display.setHorizontalAlignment(JTextField.RIGHT);
        frame.add(display, BorderLayout.NORTH);

        // Panel for buttons
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 4, 5, 5));

        String[] buttons = {
                "7","8","9","/",
                "4","5","6","*",
                "1","2","3","-",
                "0","+","=","C",
                "sin","cos","tan","log",
                "ln"
        };

        for (String text : buttons) {
            JButton btn = new JButton(text);
            btn.addActionListener(this);
            panel.add(btn);
        }

        frame.add(panel, BorderLayout.CENTER);
        frame.setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();

        // Numbers
        if (cmd.matches("[0-9]")) {
            display.setText(display.getText() + cmd);
        }

        // Operators
        else if (cmd.matches("[+\\-*/]")) {
            num1 = Double.parseDouble(display.getText());
            operator = cmd;
            display.setText("");
        }

        // Equals
        else if (cmd.equals("=")) {
            num2 = Double.parseDouble(display.getText());

            switch (operator) {
                case "+": display.setText("" + (num1 + num2)); break;
                case "-": display.setText("" + (num1 - num2)); break;
                case "*": display.setText("" + (num1 * num2)); break;
                case "/": display.setText("" + (num1 / num2)); break;
            }
        }

        // Clear
        else if (cmd.equals("C")) {
            display.setText("");
        }

        // Scientific functions
        else {
            double value = Double.parseDouble(display.getText());

            switch (cmd) {
                case "sin": display.setText("" + Math.sin(value)); break;
                case "cos": display.setText("" + Math.cos(value)); break;
                case "tan": display.setText("" + Math.tan(value)); break;
                case "log": display.setText("" + Math.log10(value)); break;
                case "ln": display.setText("" + Math.log(value)); break;
            }
        }
    }

    public static void main(String[] args) {
        new CalculatorGUI();
    }
}