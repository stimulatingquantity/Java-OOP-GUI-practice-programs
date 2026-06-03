import javax.swing.*;
import java.awt.*;

public class MyApp extends JFrame {
    public MyApp() {
        // Basic window settings
        this.setTitle("Swing Components Demo");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(500, 500);
        this.setLayout(null); // We use null to manually place items for now

        // Creating the Layered Pane
        JLayeredPane layeredPane = new JLayeredPane();
        layeredPane.setBounds(0, 0, 500, 500);
        this.add(layeredPane);
        // 1. Create the buttons
        JRadioButton easyButton = new JRadioButton("Easy");
        JRadioButton hardButton = new JRadioButton("Hard");

// 2. Group them so only one can be selected
        ButtonGroup group = new ButtonGroup();
        group.add(easyButton);
        group.add(hardButton);

// 3. Position them (since we used null layout)
        easyButton.setBounds(50, 50, 100, 30);
        hardButton.setBounds(50, 80, 100, 30);

// 4. Add them to the window
        this.add(easyButton);
        this.add(hardButton);

        this.setVisible(true);
    }

    public static void main(String[] args) {
        new MyApp();
    }
}