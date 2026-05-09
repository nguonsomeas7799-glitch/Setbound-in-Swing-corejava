 import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JFrame;

public class FlowLayoutDemo2 {
   public static void main(String[] args){
      JFrame f = new JFrame("LEFT FlowLayout ");
      f.setLayout(new FlowLayout(FlowLayout.LEFT));
      
      f.add(new JButton("Java"));
      f.add(new JButton("Python"));
      f.add(new JButton("C++"));       
      
      f.setSize(400,200);
      f.setVisible(true);
      f.setLocationRelativeTo(null);  // center the frame
      f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
   }
}
