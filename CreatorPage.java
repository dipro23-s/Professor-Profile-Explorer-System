import javax.swing.*;
import java.awt.*;

public class CreatorPage {
    
    JFrame frame = new JFrame("Instructor and Contributors");

    public CreatorPage() {
        frame.setSize(1000, 800);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(15, 23, 42));
        JLabel heading = new JLabel("Instructor and Contributors", SwingConstants.CENTER);
        heading.setFont(new Font("Serif", Font.BOLD, 32));
        heading.setForeground(Color.WHITE);
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);
        heading.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        panel.add(heading);

        panel.add(createProfileSection(
                "WhatsApp_Image_2024-12-27_at_10.51.01-removebg-preview.png",
                "Mohammad Shahariar Kabir Shakib",
                "American International University, Bangladesh",
                "24-57994-2@student.aiub.edu"
        ));
        panel.add(createProfileSection(
                "FrameSimple-removebg-preview.png",
                "Mazid-Ul-Haq",
                "American International University, Bangladesh",
                "mazid@aiub.edu"
        ));

        panel.add(createProfileSection(
                "WhatsApp_Image_2025-05-24_at_13.51.38-removebg-preview.png",
                "Nasiba Tasnim Nishat",
                "American International University, Bangladesh",
                "24-57998-2@student.aiub.edu"
        ));

        JScrollPane scrollPane = new JScrollPane(panel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        frame.getContentPane().add(scrollPane);
        frame.setVisible(true);
    }

    private JPanel createProfileSection(String imagePath, String name, String university, String email) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(new Color(30, 41, 59));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEmptyBorder(10, 20, 10, 20),
                BorderFactory.createLineBorder(Color.GRAY, 1)
        ));

        
        JPanel imageBox = new JPanel();
        imageBox.setBackground(new Color(51, 65, 85));
        imageBox.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        imageBox.setAlignmentX(Component.CENTER_ALIGNMENT);

        ImageIcon icon = new ImageIcon(imagePath);
        JLabel imageLabel = new JLabel(icon);
        imageBox.add(imageLabel);
        card.add(imageBox);
        JPanel textBox = new JPanel();
        textBox.setLayout(new BoxLayout(textBox, BoxLayout.Y_AXIS));
        textBox.setBackground(new Color(30, 41, 59));
        textBox.setBorder(BorderFactory.createEmptyBorder(10, 10, 20, 10));
        textBox.setAlignmentX(Component.CENTER_ALIGNMENT);

        textBox.add(createTextLabel(name, 18, Color.WHITE));
        textBox.add(createTextLabel(university, 14, Color.WHITE));
        textBox.add(createTextLabel(email, 14, Color.CYAN));

        card.add(Box.createVerticalStrut(10));
        card.add(textBox);
        card.add(Box.createVerticalStrut(20)); 

        return card;
    }

    private JLabel createTextLabel(String text, int size, Color color) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("SansSerif", Font.PLAIN, size));
        label.setForeground(color);
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        label.setHorizontalAlignment(SwingConstants.CENTER);
        return label;
    }
    
}