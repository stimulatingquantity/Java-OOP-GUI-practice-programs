import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

abstract class Appliance{
    protected String name;
    abstract void operate();
}

class InvalidTemperatureException extends Exception{
    public InvalidTemperatureException(String str){
        super(str);
    }
}
class AirConditioner extends Appliance{
    int temperature;

    void setTemperature(int temp) throws InvalidTemperatureException{
//        if (temp < 30 && temp > 16){
        temperature = temp;
//        }
//        else {
//            throw new InvalidTemperatureException("set corret temperature");
//        }
        if (temp < 16 || temp > 30){
            throw new InvalidTemperatureException("Temperature out of range (16-30).");
        }
    }
    @Override
    void operate() {
        System.out.println("cooling"+  name + "at" + temperature);
    }
}

class Frame_ extends JFrame implements ActionListener {
    JButton btn;
    JLabel label;
    JTextField text;
    public Frame_(){
        this.setLayout(new FlowLayout());
        this.setSize(400, 500);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        text = new JTextField(20);
        btn = new JButton("Set Temperature");
        label = new JLabel("will show temperature here");
        this.add(text);
        this.add(btn);
        this.add(label);

        btn.addActionListener(this);

        this.setVisible(true);

    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource()==btn){
            int value;
            value = Integer.parseInt(text.getText());
            AirConditioner condition = new AirConditioner();
            try {
                condition.setTemperature(value);
                label.setText("new temperature set: " + condition.temperature);
            } catch (InvalidTemperatureException ex) {
                label.setText("Temperature out of range (16-30).");
            }
            finally {
                System.out.println("executed!!!!!!!!");
            }
        }
    }
}
public class SmartHomeApplianceController {
    static void main(String[] args) {
        new Frame_();
    }
}
