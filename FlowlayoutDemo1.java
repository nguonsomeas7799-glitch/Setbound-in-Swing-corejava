import java.awt.FlowLayout;
import javax.swing.*;
public class FlowlayoutDemo1{
    public static void main(String[] args){
        JFrame f = new JFrame("Flowlayout Example");
        f.setLayout(new FlowLayout());
        f.setSize(300,200);
        f.add(new JButton("Button 1:"));
        f.add(new JButton("Button 2:"));
        f.add(new JButton("Button 3:"));
        f.setVisible(true);
        f.setLocationRelativeTo(null);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        



    }
}