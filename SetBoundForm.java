import java.awt.Button;
import java.awt.Checkbox;
import java.awt.Font;
import java.awt.Frame;
import java.awt.Label;
import java.awt.TextField;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

 public class SetBoundForm extends Frame {
   private final TextField txtUser;
   private final TextField txtPass;
   private final Checkbox showPass;

   SetBoundForm() {
      setTitle("Login Form");
      setSize(400, 300);
      setLayout(null);
      setVisible(true);
      setLocationRelativeTo(null);

      Label title = new Label("Login Form");
      title.setBounds(150, 30, 120, 20);
      title.setFont(new Font("Arial", Font.BOLD, 20));

      Label userLabel = new Label("Username:");
      userLabel.setBounds(50, 70, 80, 20);

      txtUser = new TextField(30);
      txtUser.setBounds(150, 70, 200, 20);

      Label passLabel = new Label("Password:");
      passLabel.setBounds(50, 100, 80, 20);

      txtPass = new TextField(30);
      txtPass.setBounds(150, 100, 200, 20);
      txtPass.setEchoChar('*');

      showPass = new Checkbox("Show password");
      showPass.setBounds(150, 130, 120, 20);

      Button btnLogin = new Button("Login");
      btnLogin.setBounds(150, 170, 80, 23);

      add(title);
      add(userLabel);
      add(txtUser);
      add(passLabel);
      add(txtPass);
      add(showPass);
      add(btnLogin);

      addWindowListener(new WindowAdapter() {
         @Override
         public void windowClosing(WindowEvent e) {
            dispose();
         }
      });
   }

   public static void main(String[] args) {
      new SetBoundForm();
   }
}
