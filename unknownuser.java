import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class unknownuser implements ActionListener {
    // UI Components
    JFrame frame;
    JButton loginButton;
    JButton createAccountButton;
    JPanel leftPanel;
    JPanel rightPanel;
    JLabel leftLabel;
    JTextArea rightLabel;

    // Initialize and display the welcome screen
    public void initializeUI() {
        setupFrame(); 
        setupTopBar();
        setupButtons();
        setupLeftPanel(); 
        setupRightPanel(); 
        displayFrame(); 
    }
    
    // Configure main application window
    private void setupFrame() {
        frame = new JFrame("Game Library");
        frame.setSize(800, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null); // Manual positioning
        frame.getContentPane().setBackground(Color.DARK_GRAY);
    }
    
    // top header bar
    private void setupTopBar() {
        JLabel topBar = new JLabel("Welcome to Game Library", SwingConstants.CENTER);
        topBar.setOpaque(true);
        topBar.setBackground(Color.PINK);
        topBar.setForeground(Color.BLACK);
        topBar.setFont(new Font("Arial", Font.BOLD, 20));
        topBar.setBounds(0, 0, 800, 50);
        frame.add(topBar);
    }
    
    // Create login and account buttons
    private void setupButtons() {
        // Login button
        loginButton = new JButton("Log in");
        loginButton.setBounds(580, 10, 90, 30);
        loginButton.setBackground(Color.BLACK);
        loginButton.setForeground(Color.CYAN);
        loginButton.setFocusPainted(false);
        loginButton.addActionListener(this);
        frame.add(loginButton);

        // Create account button
        createAccountButton = new JButton("Create Account");
        createAccountButton.setBounds(680, 10, 110, 30);
        createAccountButton.setBackground(Color.BLACK);
        createAccountButton.setForeground(Color.CYAN);
        createAccountButton.setFocusPainted(false);
        createAccountButton.addActionListener(this);
        frame.add(createAccountButton);
    }
    
    // Setup left panel with image
    private void setupLeftPanel() {
        leftPanel = new JPanel();
        leftPanel.setBounds(0, 50, 400, 450);
        leftPanel.setBackground(Color.WHITE);
        leftPanel.setLayout(new BorderLayout());
        
        leftLabel = new JLabel();
        leftLabel.setHorizontalAlignment(SwingConstants.CENTER);
        loadLeftImage(); // Load and display image
        
        leftPanel.add(leftLabel, BorderLayout.CENTER);
        frame.add(leftPanel);
    }
    
    // Load image from URL for left panel
    private void loadLeftImage() {
        try {
            String imageUrl = "https://images.unsplash.com/photo-1550745165-9bc0b252726f?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=1000&q=80";
            ImageIcon image = new ImageIcon(new java.net.URL(imageUrl));
            
            if (image.getIconWidth() == -1) {
                throw new Exception("Failed to load image from URL");
            }
            
            // Resize image to fit panel
            Image resizedImage = image.getImage().getScaledInstance(380, 430, Image.SCALE_SMOOTH);
            leftLabel.setIcon(new ImageIcon(resizedImage));
            
        } catch (Exception e) {
            leftLabel.setText("Image not found: " + e.getMessage());
            leftLabel.setForeground(Color.RED);
        }
    }
    
    // Setup right panel with welcome text
    private void setupRightPanel() {
        rightPanel = new JPanel();
        rightPanel.setBounds(400, 50, 400, 450);
        rightPanel.setBackground(Color.WHITE);
        rightPanel.setLayout(new BorderLayout());
        rightPanel.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        
        setupWelcomeTitle(); 
        setupWelcomeText(); 
        frame.add(rightPanel);
    }
    
    //welcome title for right panel 
    private void setupWelcomeTitle() {
        JLabel welcomeTitle = new JLabel("WELCOME TO GAME LIBRARY", SwingConstants.CENTER);
        welcomeTitle.setFont(new Font("Arial", Font.BOLD, 16));
        welcomeTitle.setOpaque(true);
        welcomeTitle.setBackground(Color.BLACK);
        welcomeTitle.setForeground(Color.WHITE);
        welcomeTitle.setPreferredSize(new Dimension(400, 40));
        rightPanel.add(welcomeTitle, BorderLayout.NORTH);
    }
    
    //welcome message 
    private void setupWelcomeText() {
        rightLabel = new JTextArea();
        String welcomeMessage = "Welcome to the Ultimate Game Story Library!\n\n" +
                "Dive into the rich narratives and epic tales that make video games " +
                "one of the most powerful storytelling mediums of our time.\n\n" +
                "OUR MISSION:\n" +
                "We preserve and celebrate the art of video game storytelling. " +
                "From the emotional journeys of RPGs to the gripping narratives of " +
                "action-adventure games, we provide comprehensive story summaries, " +
                "character analyses, and plot explanations.\n\n" +
                "WHAT YOU'LL FIND HERE:\n" +
                "• Complete story summaries of popular games\n" +
                "• Character backgrounds and development arcs\n" +
                "• Plot analysis and thematic exploration\n" +
                "• Story spoilers (clearly marked for your protection)\n" +
                "• Connections between game series and sequels\n" +
                "• Hidden lore and easter eggs explained\n\n" +
                "Whether you're revisiting a favorite game's story, understanding " +
                "a complex plot, or discovering new narrative masterpieces, " +
                "our library is your gateway to the incredible worlds of gaming storytelling.\n\n" +
                "Join our community of story enthusiasts today!";
        
        // text area and something
        rightLabel.setText(welcomeMessage);
        rightLabel.setLineWrap(true);
        rightLabel.setWrapStyleWord(true);
        rightLabel.setEditable(false);
        rightLabel.setBackground(Color.WHITE);
        rightLabel.setFont(new Font("Arial", Font.PLAIN, 13));
        rightLabel.setMargin(new Insets(15, 15, 15, 15));
        
        //the scrolling
        JScrollPane scrollPane = new JScrollPane(rightLabel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1));
        
        rightPanel.add(scrollPane, BorderLayout.CENTER);
    }
    
    // Display the completed frame
    private void displayFrame() {
        frame.setVisible(true);
    }
    
    // Handle button clicks
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == loginButton) {
            frame.dispose(); // Close welcome screen
            emailandpassword account = emailandpassword.getInstance();
            Loginparts login = new Loginparts(account.getloginuser()); // Open login
        } else if (e.getSource() == createAccountButton) {
            frame.dispose(); // Close welcome screen
            createacc newacc = new createacc(); // Open account creation
        }
    }
}