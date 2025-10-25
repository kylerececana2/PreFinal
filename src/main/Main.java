package Main;

import config.dbConnect;
import java.util.*;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        dbConnect conf = new dbConnect(); 
        dbConnect.connectDB();

        int action;

        while (true) {
            System.out.println("\n===== LOAN TRACKING SYSTEM =====");
            System.out.println("[1] Register User");
            System.out.println("[2] Login");
            System.out.println("[3] View Users");
            System.out.println("[4] Update User");
            System.out.println("[5] Delete User");
            System.out.println("[0] Exit");
            System.out.print("Enter Action: ");

            while (!sc.hasNextInt()) {
                System.out.print("Please enter a valid number: ");
                sc.next();
            }
            action = sc.nextInt();
            sc.nextLine();

            switch (action) {
            
                case 1:
                    System.out.println("\n--- REGISTER NEW USER ---");
                    System.out.print("Enter Full Name: ");
                    String fullName = sc.nextLine();
                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();
                    System.out.print("Enter Password: ");
                    String password = sc.nextLine();
                    System.out.print("Enter User Type (e.g., Client/Admin): ");
                    String userType = sc.nextLine();

                    // Check if email already exists
                    List<Map<String, Object>> existing = conf.fetchRecords(
                        "SELECT * FROM users WHERE email = ?", email
                    );
                    if (!existing.isEmpty()) {
                        System.out.println("Email already exists!");
                    } else {
                        String sql = "INSERT INTO users (full_name, email, password, user_type) VALUES (?, ?, ?, ?)";
                        conf.addRecord(sql, fullName, email, password, userType);
                        System.out.println("User registered successfully!");
                    }
                    break;

            
                case 2:
                    System.out.println("\n--- USER LOGIN ---");
                    System.out.print("Enter Email: ");
                    String emailLogin = sc.nextLine();
                    System.out.print("Enter Password: ");
                    String passwordLogin = sc.nextLine();

                    List<Map<String, Object>> result = conf.fetchRecords(
                        "SELECT * FROM users WHERE email = ? AND password = ?",
                        emailLogin, passwordLogin
                    );

                    if (result.isEmpty()) {
                        System.out.println("Invalid email or password.");
                    } else {
                        Map<String, Object> user = result.get(0);
                        System.out.println("Login successful! Welcome, " + user.get("full_name") + " (" + user.get("user_type") + ")");
                    }
                    break;

          
                case 3:
                    System.out.println("\n--- VIEW ALL USERS ---");
                    String viewSql = "SELECT * FROM users ORDER BY Issue_id";
                    String[] headers = {"User ID", "Full Name", "Email", "User Type"};
                    String[] columns = {"Issue_id", "full_name", "email", "user_type"};
                    conf.viewRecords(viewSql, headers, columns);
                    break;

            
                case 4:
                    System.out.println("\n--- UPDATE USER ---");
                    System.out.print("Enter User ID to Update: ");
                    int uid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter New Full Name: ");
                    String newName = sc.nextLine();
                    System.out.print("Enter New Email: ");
                    String newEmail = sc.nextLine();
                    System.out.print("Enter New Password: ");
                    String newPass = sc.nextLine();
                    System.out.print("Enter New User Type: ");
                    String newUserType = sc.nextLine();

                    String updateSQL = "UPDATE users SET full_name=?, email=?, password=?, user_type=? WHERE Issue_id=?";
                    conf.updateRecord(updateSQL, newName, newEmail, newPass, newUserType, uid);
                    System.out.println("User updated successfully!");
                    break;

    
                case 5:
                    System.out.println("\n--- DELETE USER ---");
                    System.out.print("Enter User ID to Delete: ");
                    int delId = sc.nextInt();
                    sc.nextLine();

                    // Confirm deletion
                    System.out.print("Are you sure you want to delete user with ID " + delId + "? (y/n): ");
                    String confirm = sc.nextLine();
                    if (confirm.equalsIgnoreCase("y")) {
                        String delSQL = "DELETE FROM users WHERE Issue_id=?";
                        conf.deleteRecord(delSQL, delId);
                        System.out.println("User deleted successfully!");
                    } else {
                        System.out.println("Deletion cancelled.");
                    }
                    break;

           
                case 0:
                    System.out.println("Exiting system... Goodbye!");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid Action! Try again.");
            }
        }
    }
}