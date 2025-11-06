import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class Loginparts implements ActionListener{
	// UI Components
	JPanel panel = new JPanel();
	JFrame frame = new JFrame();
	JButton button = new JButton("Sign In");
	JTextField UserId = new JTextField();
	JPasswordField UserPass = new JPasswordField();
	JLabel laber = new JLabel("Email");
	JLabel passlaber = new JLabel("Password");
	JLabel mistake = new JLabel("Wrong password");
	JLabel textlabel = new JLabel("Log in to your account");
	 
	// Stores login credentials
	HashMap<String,String> info = new HashMap<String, String>();
	
	//sets up login screen
	Loginparts(HashMap<String,String> logininfo){
		info = logininfo; // Store user data
		setupUI(); 
	}
	
	// Setup all UI components and layout
	private void setupUI() {
		setupComponents();
		setupFrame(); 
	}
	
	// Position and style
	private void setupComponents() {
		// Email label and field
		laber.setBounds(125, 150, 75, 25);
		laber.setForeground(Color.BLACK);
		UserId.setBounds(125, 175, 200, 25);
		
		// Password label and field
		passlaber.setBounds(125, 225, 75, 25);
		passlaber.setForeground(Color.BLACK);
		UserPass.setBounds(125, 250, 200, 25);
		
		// Login button
		button.setBounds(125, 325, 200, 25);
		button.setForeground(Color.CYAN);
		button.setBackground(Color.BLACK);
		button.addActionListener(this); 
		
		// Title and error message
		textlabel.setBounds(125, 50, 250, 40);
		textlabel.setFont(new Font(null, Font.ITALIC, 20));
		textlabel.setForeground(Color.BLACK);
		
		mistake.setBounds(125, 35, 200, 25);
		mistake.setForeground(Color.BLACK);
		mistake.setVisible(false); 
	}
	
	// Configure main application window
	private void setupFrame() {
		// Add all components to frame
		frame.add(textlabel);
		frame.add(laber);
		frame.add(passlaber);
		frame.add(UserId);
		frame.add(UserPass);
		frame.add(button);
		frame.add(mistake);
		
		// Background panel styling
		panel.setBackground(Color.PINK);
		panel.setBounds(20, 40, 500, 1000);
		frame.add(panel);
		
		// Frame settings
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setSize(420, 420);
		frame.setLayout(null); 
		frame.setVisible(true);
	}

	// Handle login button click
	public void actionPerformed(ActionEvent e) {
		// Get user input
		String username = UserId.getText();
		String password = new String(UserPass.getPassword());
		
		// Check credentials
		if(info.containsKey(username) && info.get(username).equals(password)) {
			// If login success
			mistake.setVisible(false);
			textlabel.setForeground(Color.GREEN);
			textlabel.setText("Login Successful");
			frame.dispose(); // Close login window
			Lobby ourlobby = new Lobby(); // Open main app
		} else {
			// if login failed
			mistake.setVisible(true);
		}
	}
}