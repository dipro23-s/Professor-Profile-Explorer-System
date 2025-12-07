import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.util.HashMap;
import java.util.Scanner;

public class LoginPage extends JFrame implements ActionListener {

    private JTextField userField;
    private JPasswordField passField;
    private JLabel message;

    private static HashMap<String, String> users = new HashMap<>();

    public LoginPage() {
        setTitle("Login - Quantum Access Terminal");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        getContentPane().setBackground(new Color(15, 23, 42));

        loadUsers();

        // Title
        JLabel title = new JLabel("🧬 ACCESS PANEL");
        title.setForeground(new Color(0, 255, 255));
        title.setFont(new Font("Consolas", Font.BOLD, 24));
        title.setBounds(140, 30, 300, 30);
        add(title);

        // Panel for Login Form
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBounds(90, 80, 320, 230);
        panel.setBackground(new Color(30, 41, 59, 180)); // translucent dark
        panel.setBorder(BorderFactory.createLineBorder(new Color(0, 255, 255), 2));
        add(panel);

        // User label
        JLabel userLabel = new JLabel("Email:");
        userLabel.setBounds(20, 20, 100, 25);
        userLabel.setForeground(new Color(173, 216, 230));
        userLabel.setFont(new Font("Consolas", Font.BOLD, 14));
        panel.add(userLabel);

        userField = new JTextField();
        userField.setBounds(100, 20, 180, 30);
        styleField(userField);
        panel.add(userField);

        // Password label
        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(20, 70, 100, 25);
        passLabel.setForeground(new Color(173, 216, 230));
        passLabel.setFont(new Font("Consolas", Font.BOLD, 14));
        panel.add(passLabel);

        passField = new JPasswordField();
        passField.setBounds(100, 70, 180, 30);
        styleField(passField);
        panel.add(passField);

        // Login Button
        JButton loginButton = new JButton("LOGIN");
        loginButton.setBounds(100, 120, 120, 35);
        styleButton(loginButton);
        loginButton.addActionListener(this);
        panel.add(loginButton);

        // Message
        message = new JLabel();
        message.setBounds(20, 170, 280, 25);
        message.setForeground(Color.LIGHT_GRAY);
        message.setFont(new Font("Consolas", Font.ITALIC, 12));
        panel.add(message);

        setVisible(true);
    }

    private void styleField(JTextField field) {
        field.setBackground(new Color(20, 25, 45));
        field.setForeground(Color.WHITE);
        field.setCaretColor(Color.WHITE);
        field.setFont(new Font("Consolas", Font.PLAIN, 14));
        field.setBorder(BorderFactory.createLineBorder(new Color(0, 255, 255), 1));
    }

    private void styleButton(JButton button) {
        button.setBackground(new Color(0, 255, 255));
        button.setForeground(new Color(15, 23, 42));
        button.setFont(new Font("Consolas", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder());

        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                button.setBackground(new Color(0, 220, 220));
            }

            public void mouseExited(MouseEvent e) {
                button.setBackground(new Color(0, 255, 255));
            }
        });
    }

    private void loadUsers() {
        try (Scanner sc = new Scanner(new File("users.txt"))) {
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] parts = line.split(",");
                if (parts.length >= 4) {
                    String email = parts[0].trim().toLowerCase();
                    String password = parts[3].trim();
                    users.put(email, password);
                }
            }
            System.out.println("Loaded users: " + users.keySet());
        } catch (Exception e) {
            System.out.println("No user file found or error reading users.txt");
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String user = userField.getText().trim().toLowerCase();
        String pass = new String(passField.getPassword()).trim();

        if (users.containsKey(user) && users.get(user).equals(pass)) {
            message.setForeground(new Color(0, 255, 0));
            message.setText("✅ Login successful! You can explore now.");
        } else {
            message.setForeground(Color.RED);
            message.setText("❌ Invalid credentials! Try again.");
        }
    }
}