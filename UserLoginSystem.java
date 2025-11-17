import java.util.*; 
public class UserLoginSystem { 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); 
        String username = ""; String password = ""; 
        System.out.println("===== Simple User Login System ====="); System.out.println("\n--- Registration ---"); 
        System.out.print("Create a username: "); 
        username = sc.nextLine(); 
        System.out.print("Create a password: "); 
        password = sc.nextLine(); 
        System.out.println("\n Registration successful! You can now log in.\n"); 
        boolean loggedIn = false; 
        int maxAttempts = 3; 
        for (int attempt = 1; attempt <= maxAttempts; attempt++) { System.out.println("--- Login ---"); 
        System.out.print("Enter username: "); 
        String inputUser = sc.nextLine(); 
        System.out.print("Enter password: "); 
        String inputPass = sc.nextLine(); 
        if (inputUser.equals(username) && inputPass.equals(password)) {
            loggedIn = true;
            break;
            } else { System.out.println("\n Invalid username or password."); 
            System.out.println("Attempts left: " + (maxAttempts - attempt)); 
            System.out.println();
            }
            } 
            if (loggedIn) { 
                System.out.println("\n Login successful! Welcome, " + username + "!");
                }
                else { System.out.println("\n Too many failed attempts. Access denied!");
                } sc.close(); 
    } 
}