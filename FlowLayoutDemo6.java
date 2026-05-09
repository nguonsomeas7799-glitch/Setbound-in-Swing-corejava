 
import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class FlowLayoutDemo6 {  
   public static void main(String[] args){
      JFrame f = new JFrame("Login");
      f.setLayout(new FlowLayout());
      
      f.add(new JLabel("Username:"));
      f.add(new JTextField(12));
      
      f.add(new JLabel("Password:"));
      f.add(new JPasswordField(12));
      f.add(new JButton("Login:"));         
      
      f.setSize(500,200);
      f.setVisible(true);
      f.setLocationRelativeTo(null); // center the frame
      f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
   }
}
