import javax.swing.*;
import java.awt.*;
import java.io.FileWriter;
import java.io.PrintWriter;

public class RegistrationPage {
    JFrame frame = new JFrame("Registration");
    JTextField nameField = new JTextField();
    JTextField userField = new JTextField();
    JTextField emailField = new JTextField();
    JPasswordField passField = new JPasswordField();
    JLabel message = new JLabel();
    JButton registerButton = new JButton("Register");

    public RegistrationPage() {
        frame.setSize(400, 350);
        frame.setLayout(null);

        frame.add(new JLabel("Name:")).setBounds(50, 30, 100, 25);
        frame.add(nameField).setBounds(150, 30, 180, 25);

        frame.add(new JLabel("Username:")).setBounds(50, 70, 100, 25);
        frame.add(userField).setBounds(150, 70, 180, 25);

        frame.add(new JLabel("Email:")).setBounds(50, 110, 100, 25);
        frame.add(emailField).setBounds(150, 110, 180, 25);

        frame.add(new JLabel("Password:")).setBounds(50, 150, 100, 25);
        frame.add(passField).setBounds(150, 150, 180, 25);

        frame.add(registerButton).setBounds(150, 200, 100, 30);
        frame.add(message).setBounds(100, 250, 250, 25);

        registerButton.addActionListener(e -> registerUser());

        frame.setVisible(true);
    }

    private void registerUser() {

        try (PrintWriter pw = new PrintWriter(new FileWriter("users.txt", true))) {
            pw.println(nameField.getText() + "," + userField.getText() + "," +
                       emailField.getText() + "," + new String(passField.getPassword()));
            message.setForeground(Color.GREEN);
            message.setText("Registration Successful!");
        } 
        
        catch(Exception e) 
        
        {

            message.setForeground(Color.RED);
            message.setText("Error saving data.");
            
        }
        
    }
}