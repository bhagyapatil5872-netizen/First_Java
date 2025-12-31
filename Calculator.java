
import java.awt.*;
import javax.swing.*;

public class Calculator {
    
    public static void main(String args[]) {
        
        JFrame frame = new JFrame();
        frame.setSize(200, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);
        // frame.setBackground(new Color(177,89,45));
        frame.setLocation(500, 500);


        JPanel panel = new JPanel();
        panel.setBackground(new Color(0,0,0));
        panel.setBounds(0,0,frame.getWidth(), frame.getHeight());

        frame.add(panel);
        frame.setVisible(true);


    }
}
