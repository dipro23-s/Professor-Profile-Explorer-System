import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class Explore extends JFrame {
    private JTextField nameField, emailField;
    private JComboBox<String> specialityBox, degreeBox;
    private JButton addButton, showButton;
    private JTable table;
    private DefaultTableModel tableModel;

    public Explore() {
        setTitle("Add Researchers");
        setSize(800, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);
        setResizable(false);
        getContentPane().setBackground(new Color(15, 23, 42));

        JLabel heading = new JLabel("Add Researchers");
        heading.setBounds(270, 10, 300, 40);
        heading.setFont(new Font("Serif", Font.BOLD, 24));
        heading.setForeground(Color.WHITE);
        add(heading);

        
        addLabel("Name:", 60);
        nameField = addTextField(60);

        addLabel("Email:", 100);
        emailField = addTextField(100);

        addLabel("Speciality:", 140);
        specialityBox = addComboBox(140, new String[]{"CS", "MATH", "PHYSICS"});

        addLabel("Degree:", 180);
        degreeBox = addComboBox(180, new String[]{"Post Doc", "Doctorate", "Masters", "Bachelors"});

        // Add and Show Buttons Side by Side
        addButton = new JButton("Add Specialist");
        addButton.setBounds(200, 230, 180, 35);
        styleButton(addButton);
        add(addButton);

        showButton = new JButton("Show All");
        showButton.setBounds(410, 230, 120, 35);
        styleButton(showButton);
        add(showButton);

        // Table with Scroll
        tableModel = new DefaultTableModel(new String[]{"Name", "Email", "Speciality", "Degree"}, 0);
        table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(100, 280, 600, 250);
        add(scrollPane);

        // Actions
        addButton.addActionListener(e -> addSpecialist());
        showButton.addActionListener(e -> loadSpecialists());

        setVisible(true);
    }

    private void addLabel(String text, int y) {
        JLabel label = new JLabel(text);
        label.setBounds(120, y, 100, 30);
        label.setForeground(Color.WHITE);
        add(label);
    }

    private JTextField addTextField(int y) {
        JTextField field = new JTextField();
        field.setBounds(220, y, 400, 30);
        add(field);
        return field;
    }

    private JComboBox<String> addComboBox(int y, String[] items) {
        JComboBox<String> box = new JComboBox<>(items);
        box.setBounds(220, y, 400, 30);
        add(box);
        return box;
    }

    private void styleButton(JButton button) {
        button.setBackground(new Color(88, 101, 242));
        button.setForeground(Color.WHITE);
        button.setFont(new Font("SansSerif", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createLineBorder(new Color(0, 255, 255), 1));
    }

    private void addSpecialist() {
        String name = nameField.getText().trim();
        String email = emailField.getText().trim();
        String speciality = (String) specialityBox.getSelectedItem();
        String degree = (String) degreeBox.getSelectedItem();

        if (name.isEmpty() || email.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Name and Email cannot be empty.", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (emailExists(email)) {
            JOptionPane.showMessageDialog(this, "This email already exists. Cannot add this researcher.", "Duplicate Email", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("specialist.txt", true))) {
            writer.write(name + "," + email + "," + speciality + "," + degree);
            writer.newLine();
            JOptionPane.showMessageDialog(this, "Specialist added successfully!");
            nameField.setText("");
            emailField.setText("");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error writing to file.", "File Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private boolean emailExists(String email) {
        try (BufferedReader reader = new BufferedReader(new FileReader("specialist.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length >= 2 && data[1].equalsIgnoreCase(email)) {
                    return true;
                }
            }
        } catch (IOException e) {
            // ignore or log
        }
        return false;
    }

    private void loadSpecialists() {
        tableModel.setRowCount(0);
        try (BufferedReader reader = new BufferedReader(new FileReader("specialist.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 4) {
                    tableModel.addRow(data);
                }
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error reading file.", "File Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        new Explore();
    }
}
