package shinchan;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class profile extends JFrame implements ActionListener {

    private JPanel cards;   // holds all "pages"
    private CardLayout cardLayout;

    private JButton parentsBtn, sisterBtn, shinchanBtn;

    profile() {
        // Frame setup
        this.setTitle("Profile Card");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(500, 500);
        this.setLayout(new BorderLayout());

        // ----- HEADER -----
        JPanel header = new JPanel();
        JLabel title = new JLabel("SHINCHAN FAMILY");
        title.setFont(new Font("MV Boli", Font.BOLD, 30));
        header.add(title);

        // ----- FOOTER (navigation buttons) -----
        JPanel footer = new JPanel();
        shinchanBtn = new JButton("Shinchan");
        parentsBtn = new JButton("Parents");
        sisterBtn = new JButton("Sister");

        shinchanBtn.addActionListener(this);
        parentsBtn.addActionListener(this);
        sisterBtn.addActionListener(this);

        footer.add(shinchanBtn);
        footer.add(parentsBtn);
        footer.add(sisterBtn);

        // ----- CENTER (cards container) -----
        cardLayout = new CardLayout();
        cards = new JPanel(cardLayout);

        // Page 1: Shinchan
        JPanel shinchanPanel = new JPanel(new BorderLayout());
        JLabel shinchanLabel = new JLabel("<html>Name: ShinChan<br>Age: 5 years<br>School: Futaba Kindergarten</html>", JLabel.CENTER);
        ImageIcon shin = new ImageIcon("Shinchan.png");
        Image scaledShin = shin.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);
        shinchanLabel.setIcon(new ImageIcon(scaledShin));
        shinchanLabel.setHorizontalTextPosition(JLabel.CENTER);
        shinchanLabel.setVerticalTextPosition(JLabel.BOTTOM);
        shinchanPanel.add(shinchanLabel, BorderLayout.CENTER);

        // Page 2: Parents
        JPanel parentsPanel = new JPanel(new BorderLayout());
        JLabel parentsLabel = new JLabel("<html>Parents:<br>Hiroshi (Father)<br>Misae (Mother)</html>", JLabel.CENTER);
        parentsPanel.add(parentsLabel, BorderLayout.CENTER);

        // Page 3: Sister
        JPanel sisterPanel = new JPanel(new BorderLayout());
        JLabel sisterLabel = new JLabel("<html>Sister:<br>Himawari Nohara</html>", JLabel.CENTER);
        sisterPanel.add(sisterLabel, BorderLayout.CENTER);

        // Add panels to cards container
        cards.add(shinchanPanel, "Shinchan");
        cards.add(parentsPanel, "Parents");
        cards.add(sisterPanel, "Sister");

        // ----- ADD TO FRAME -----
        this.add(header, BorderLayout.NORTH);
        this.add(cards, BorderLayout.CENTER);
        this.add(footer, BorderLayout.SOUTH);

        this.setVisible(true);

        // Start by showing Shinchan
        cardLayout.show(cards, "Shinchan");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == shinchanBtn) {
            cardLayout.show(cards, "Shinchan");
        } else if (e.getSource() == parentsBtn) {
            cardLayout.show(cards, "Parents");
        } else if (e.getSource() == sisterBtn) {
            cardLayout.show(cards, "Sister");
        }
    }

    public static void main(String[] args) {
        new profile();
    }
}
