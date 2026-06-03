import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public abstract class ActionListenerClass {
    public ActionListenerClass(String buttonClicked) {
    }

    public void ActionListen(String str ){

        ActionListener ListenAction = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JLabel label = new JLabel(str);

            }
        };
    }

    public abstract void actionperformed();
}
