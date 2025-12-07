import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class FrameSimple implements ActionListener {

    private JFrame frame;
    private JButton creator, login, join, explore;

    public FrameSimple() {
        frame = new JFrame("Professor Profile Explorer");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 600);
        frame.setLayout(null);
        frame.setResizable(false);
        frame.getContentPane().setBackground(new Color(15, 23, 42));

        creator = new JButton("Creator");
        login = new JButton("Login");
        join = new JButton("Join");
        explore = new JButton("EXPLORE");

        creator.setBounds(20, 20, 130, 40);
        login.setBounds(600, 20, 80, 40);
        join.setBounds(690, 20, 80, 40);
        explore.setBounds(300, 360, 200, 50);

        styleButton(creator);
        styleButton(login);
        styleButton(join);
        styleButton(explore);

        JLabel quote = new JLabel("\"__ Explore __ Discover __ Research __ Repeat __\"");
        quote.setBounds(0, 230, 800, 30);
        quote.setFont(new Font("Serif", Font.BOLD, 20));
        quote.setForeground(Color.WHITE);
        quote.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel quote1 = new JLabel("Research is formalized curiosity. It is poking and prying with a purpose.");
        quote1.setBounds(0, 270, 800, 20);
        quote1.setFont(new Font("Serif", Font.ITALIC, 16));
        quote1.setForeground(Color.LIGHT_GRAY);
        quote1.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel quote2 = new JLabel("— Zora Neale Hurston");
        quote2.setBounds(0, 290, 800, 20);
        quote2.setFont(new Font("Serif", Font.PLAIN, 14));
        quote2.setForeground(new Color(180, 180, 180));
        quote2.setHorizontalAlignment(SwingConstants.CENTER);

        login.addActionListener(e -> new LoginPage());
        join.addActionListener(e -> new RegistrationPage());
        explore.addActionListener(e -> new Explore());


        creator.addActionListener(this);
        frame.add(creator);
        frame.add(login);
        frame.add(join);
        frame.add(explore);
        frame.add(quote);
        frame.add(quote1);
        frame.add(quote2);

        frame.setVisible(true);
    }

    public void actionPerformed(ActionEvent e)
    {
        if(e.getSource() == creator)
        {
            new CreatorPage();
            frame.dispose();
        }

    }
    private void styleButton(JButton button) {
        
        button.setBackground(new Color(88, 101, 242));
        button.setForeground(Color.WHITE);
        button.setFont(new Font("SansSerif", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createLineBorder(new Color(0, 255, 255), 1));


    }
}