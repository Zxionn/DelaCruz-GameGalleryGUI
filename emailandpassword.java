import java.util.HashMap;

public class emailandpassword{
	
	// Stores username-password pairs
	HashMap<String, String> loginuser = new HashMap<String, String>();
	// Singleton instance
	private static emailandpassword instance;
		
	emailandpassword(){
		// Testing accounts
		loginuser.put("Myaccount", "12345");
		loginuser.put("Dummyaccount", "54321");
		loginuser.put("Rozhane", "Frederick");
	}
	  
	// Singleton pattern - returns the same instance always
	public static emailandpassword getInstance() {
		// Create instance if it doesn't exist
		if (instance == null) {
			instance = new emailandpassword();
		}
		return instance; // Return the single instance
	}
	
	// Getter for login data
	protected HashMap<String, String> getloginuser(){
		return loginuser; // Return all user data
	}
	
	// Create new account
	public boolean createAccount(String username, String password) {
		// Check if username already exists
		if (loginuser.containsKey(username)) {
			return false; // Username taken
		}
		// Add new user to HashMap
		loginuser.put(username, password);
		return true; // Account created successfully
	}
}