import javax.swing.JFrame;

public class Jframe_making extends JFrame {
        Jframe_making(String str){
        super(str);
        // 1. Create the frame


        // 2. Set the window size (width, height)
        this.setSize(500, 500);

        // 3. Tell the app to stop running when you click 'X'
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(null);
            this.setVisible(true);
        // 4. Make it visible

}
}