import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Lobby implements ActionListener {

    JFrame frame = new JFrame("Game Library");
    JButton loginButton = new JButton("User");
    JPanel leftPanel = new JPanel();
    JPanel rightPanel = new JPanel();
    JLabel leftLabel = new JLabel();
    JTextArea rightLabel = new JTextArea();
    JLabel gameTitle = new JLabel("The Elder Scrolls V: Skyrim", SwingConstants.CENTER);
    Lobby() {
        frame.setSize(800, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);
        frame.getContentPane().setBackground(Color.DARK_GRAY);

        JLabel topBar = new JLabel("Game Library", SwingConstants.CENTER);
        topBar.setOpaque(true);
        topBar.setBackground(Color.PINK);
        topBar.setForeground(Color.BLACK);
        topBar.setFont(new Font("Arial", Font.BOLD, 20));
        topBar.setBounds(0, 0, 800, 50);

        // Login button
        loginButton.setBounds(680, 10, 90, 30);
        loginButton.setBackground(Color.BLACK);
        loginButton.setForeground(Color.CYAN);
        loginButton.setFocusPainted(false);
        loginButton.addActionListener(this);

        // Left panel with image
        leftPanel.setBounds(0, 50, 400, 450);
        leftPanel.setBackground(Color.WHITE);
        leftPanel.setLayout(new BorderLayout());
        
        leftLabel.setHorizontalAlignment(SwingConstants.CENTER);
        //url picture
        try {
            String imageUrl = "https://hb.imgix.net/12d1d9ac840e649ca0d749b0e5d8b403d310b10e.jpeg?auto=compress,format&fit=crop&h=353&w=616&s=ea7b42b6e2b1535675ccca94ba8c0b95";
            ImageIcon gameImage = new ImageIcon(new java.net.URL(imageUrl));
            
            if (gameImage.getIconWidth() == -1) {
                throw new Exception("Failed to load image from URL");
            }
            
            // sizing of image
            Image resizedImage = gameImage.getImage().getScaledInstance(380, 430, Image.SCALE_SMOOTH);
            leftLabel.setIcon(new ImageIcon(resizedImage));
            System.out.println("URL image loaded successfully!");
            
        } catch (Exception e) {
            leftLabel.setText("<html>Failed to load online image<br>" + e.getMessage() + "</html>");
            leftLabel.setForeground(Color.RED);
            System.out.println("URL image error: " + e.getMessage());
        }
        leftPanel.add(leftLabel, BorderLayout.CENTER);

        // Right panel with text
        rightPanel.setBounds(400, 50, 400, 450);
        rightPanel.setBackground(Color.LIGHT_GRAY);
        rightPanel.setLayout(new BorderLayout());
        
        // text about mah boi skyrim
        String gameDescription = "Two hundred years have passed since the events of The Elder Scrolls IV: Oblivion, " +
                "and it is now 4E 201. The High King of Skyrim has been killed, and the threat of Civil War looms " +
                "over the land of Skyrim; One side wishes to secede from the weakened Third Empire, while the other " +
                "wishes to remain a part of it. To make matters worse, this schism is the final event in a prophecy " +
                "foretold by the Elder Scrolls that will lead to the return of the dragons under Alduin, the Nordic " +
                "god of destruction.\n\n" +
                "The player starts the game on a cart heading for the chopping block after being caught with the " +
                "Stormcloaks in an ambush by the Imperial Legion. As the player lays their head on the chopping block, " +
                "the dragon Alduin attacks. In the midst of the chaos, Hadvar, several Stormcloaks, along with their " +
                "leader and fellow prisoner, Ulfric Stormcloak, assist in the player's escape. The player may choose " +
                "between the assistance of Ralof, the Stormcloak who arrived with Ulfric, or Hadvar, the Imperial " +
                "soldier tasked with reading off the names of the prisoners being sent to their execution.\n\n" +
                "After assisting and gaining the favor of Jarl Balgruuf the Greater, The player later learns that " +
                "they are Dovahkiin, or Dragonborn, a person charged with the duty of defeating Alduin and the dragons. " +
                "Eventually, the player meets Delphine, and Esbern, two of the last remaining Blades, and becomes the " +
                "pupil of the esteemed Greybeards of High Hrothgar.";
        
        rightLabel.setText(gameDescription);
        rightLabel.setLineWrap(true);
        rightLabel.setWrapStyleWord(true);
        rightLabel.setEditable(false);
        rightLabel.setBackground(Color.LIGHT_GRAY);
        rightLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        rightLabel.setMargin(new Insets(10, 10, 10, 10)); // Add padding
        
        //scroll pane
        JScrollPane scrollPane = new JScrollPane(rightLabel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.setBorder(BorderFactory.createEmptyBorder()); // Remove border
        
        rightPanel.add(scrollPane, BorderLayout.CENTER);

        // Add title to right panel
       
        gameTitle.setFont(new Font("Arial", Font.BOLD, 18));
        gameTitle.setOpaque(true);
        gameTitle.setBackground(Color.DARK_GRAY);
        gameTitle.setForeground(Color.WHITE);
        gameTitle.setPreferredSize(new Dimension(400, 30));
        
        rightPanel.add(gameTitle, BorderLayout.NORTH);

        // Add components
        frame.add(topBar);
        frame.add(loginButton);
        frame.add(leftPanel);
        frame.add(rightPanel);

        frame.setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == loginButton) {
            frame.dispose();
            emailandpassword account = emailandpassword.getInstance();
            Loginparts login = new Loginparts(account.getloginuser());
        }
    }
}