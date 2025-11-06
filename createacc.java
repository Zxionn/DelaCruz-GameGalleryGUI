import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class createacc implements ActionListener {

    // UI Components as freaking always
    JFrame frame = new JFrame("Create your account");
    JLabel titleLabel = new JLabel("Create your account", SwingConstants.CENTER);
    JLabel userLabel = new JLabel("Your username");
    JLabel emailLabel = new JLabel("Your email");
    JLabel passLabel = new JLabel("Your password");
    JLabel repeatLabel = new JLabel("Repeat your password");
    JTextField userField = new JTextField();
    JTextField emailField = new JTextField();
    JPasswordField passField = new JPasswordField();
    JPasswordField repeatField = new JPasswordField();
    JButton backButton = new JButton("Back to Login");
    JButton saveButton = new JButton("Save Account");
    JLabel message = new JLabel();

    // idk this manage the account system
    private emailandpassword accountSystem;

    //sets up account and shows the thing
    createacc() {
        accountSystem = emailandpassword.getInstance(); // Get shared account instance
        setupFrame(); 
        setupFormPanel(); 
        displayFrame(); 
    }

    // Configure main application window
    private void setupFrame() {
        frame.setSize(800, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null); 
        frame.getContentPane().setBackground(Color.WHITE);
        setupTitle(); 
    }

    // style the title label
    private void setupTitle() {
        titleLabel.setOpaque(true);
        titleLabel.setBackground(Color.MAGENTA);
        titleLabel.setForeground(Color.BLACK);
        titleLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        titleLabel.setBounds(250, 40, 300, 50);
        frame.add(titleLabel);
    }

    // Create the form panel with all input fields
    private void setupFormPanel() {
        JPanel formPanel = new JPanel();
        formPanel.setLayout(null);
        formPanel.setBackground(Color.PINK);
        formPanel.setBounds(200, 100, 400, 330);
        
        setupFormLabels(formPanel); 
        setupFormFields(formPanel); 
        setupButtons(formPanel); 
        setupMessageLabel(formPanel); 
        
        frame.add(formPanel);
    }

    // Position all text labels in the form
    private void setupFormLabels(JPanel panel) {
        userLabel.setBounds(50, 20, 200, 25);
        emailLabel.setBounds(50, 80, 200, 25);
        passLabel.setBounds(50, 140, 200, 25);
        repeatLabel.setBounds(50, 200, 200, 25);
        
        panel.add(userLabel);
        panel.add(emailLabel);
        panel.add(passLabel);
        panel.add(repeatLabel);
    }

    // Position all input fields in the form
    private void setupFormFields(JPanel panel) {
        userField.setBounds(50, 45, 300, 30);
        emailField.setBounds(50, 105, 300, 30);
        passField.setBounds(50, 165, 300, 30);
        repeatField.setBounds(50, 225, 300, 30);
        
        panel.add(userField);
        panel.add(emailField);
        panel.add(passField);
        panel.add(repeatField);
    }

    // position action buttons
    private void setupButtons(JPanel panel) {
        // Save button
        saveButton.setBounds(230, 270, 120, 40);
        saveButton.setBackground(Color.BLACK);
        saveButton.setForeground(Color.CYAN);
        saveButton.setFocusPainted(false);
        saveButton.setFont(new Font("Arial", Font.PLAIN, 13));
        saveButton.setBorder(BorderFactory.createEmptyBorder());
        saveButton.addActionListener(this);
        
        // login button
        backButton.setBounds(50, 270, 120, 40);
        backButton.setBackground(Color.BLACK);
        backButton.setForeground(Color.CYAN);
        backButton.setFocusPainted(false);
        backButton.setFont(new Font("Arial", Font.PLAIN, 13));
        backButton.setBorder(BorderFactory.createEmptyBorder());
        backButton.addActionListener(this);
        
        panel.add(saveButton);
        panel.add(backButton);
    }

    // the status 
    private void setupMessageLabel(JPanel panel) {
        message.setBounds(50, 310, 300, 25);
        message.setForeground(Color.RED);
        panel.add(message);
    }

    // Display window
    private void displayFrame() {
        frame.setVisible(true);
    }

    // Handle button click events
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == backButton) {
            goToLoginScreen(); 
        } else if (e.getSource() == saveButton) {
            createNewAccount(); 
        }
    }

    // Return to login screen
    private void goToLoginScreen() {
        frame.dispose(); 
        emailandpassword account = emailandpassword.getInstance();
        Loginparts login = new Loginparts(account.getloginuser()); 
    }

    // Validate and create new user account
    private void createNewAccount() {
        // Get user input
        String username = userField.getText();
        String email = emailField.getText();
        String password = String.valueOf(passField.getPassword());
        String repeatPass = String.valueOf(repeatField.getPassword());

        // Validate input fields
        if (username.isEmpty() || email.isEmpty() || password.isEmpty() || repeatPass.isEmpty()) {
            message.setText("Please fill in all fields.");
        } else if (!password.equals(repeatPass)) {
            message.setText("Passwords do not match!");
        } else {
            attemptAccountCreation(username, password); 
        }
    }

    // Attempt to create new account in system
    private void attemptAccountCreation(String username, String password) {
        boolean accountCreated = accountSystem.createAccount(username, password);
        
        if (accountCreated) {
            showSuccessMessage(); 
        } else {
            showErrorMessage(); //kase may acc na
        }
    }

    // Show success message and return to login
    private void showSuccessMessage() {
        message.setForeground(Color.GREEN);
        message.setText("Account saved successfully!");
        clearFormFields(); 
        
        // Return to login after delay
        Timer timer = new Timer(2000, new ActionListener() {
            public void actionPerformed(ActionEvent evt) {
                goToLoginScreen(); 
            }
        });
        timer.setRepeats(false);
        timer.start();
    }

    // Show error message for duplicate username
    private void showErrorMessage() {
        message.setForeground(Color.RED);
        message.setText("Username already exists!");
    }

    // Clear all input fields after successful creation
    private void clearFormFields() {
        userField.setText("");
        emailField.setText("");
        passField.setText("");
        repeatField.setText("");
    }
}