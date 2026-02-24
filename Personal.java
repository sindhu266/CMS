package CollegeDB;
import java.sql.*;
import java.util.Scanner;

public class Personal {
	private Connection connection;
    private Scanner scanner;

    public Personal(Connection connection, Scanner scanner) {
        this.connection = connection;
        this.scanner = scanner;
    }

    // Add a new personal record
    public void addPersonal() {
        try {
            System.out.print("Enter Phone Number: ");
            String phoneNo = scanner.nextLine();

            if (getPersonalByPhoneNo(phoneNo)) {
                System.out.println("Record with Phone Number " + phoneNo + " already exists.");
                return;
            }

            System.out.print("Enter Email: ");
            String email = scanner.nextLine();

            System.out.print("Enter Parent's Phone Number: ");
            String parentNo = scanner.nextLine();

            String query = "INSERT INTO Personal (phone_no, email, parent_no) VALUES (?, ?, ?)";
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setString(1, phoneNo);
            ps.setString(2, email);
            ps.setString(3, parentNo);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Personal record added successfully!");
            } else {
                System.out.println("Failed to add personal record.");
            }
        } catch (SQLException e) {
            System.out.println("Error adding personal record: " + e.getMessage());
        }
    }

    // Update existing personal record by phone number
    public void updatePersonal() {
        try {
            System.out.print("Enter Phone Number to update: ");
            String phoneNo = scanner.nextLine();

            if (!getPersonalByPhoneNo(phoneNo)) {
                System.out.println("No record found with Phone Number " + phoneNo);
                return;
            }

            System.out.print("Enter new Email: ");
            String email = scanner.nextLine();

            System.out.print("Enter new Parent's Phone Number: ");
            String parentNo = scanner.nextLine();

            String query = "UPDATE Personal SET email = ?, parent_no = ? WHERE phone_no = ?";
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setString(1, email);
            ps.setString(2, parentNo);
            ps.setString(3, phoneNo);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Personal record updated successfully!");
            } else {
                System.out.println("Failed to update personal record.");
            }
        } catch (SQLException e) {
            System.out.println("Error updating personal record: " + e.getMessage());
        }
    }

    // View all personal records
    public void viewPersonal() {
        String query = "SELECT phone_no, email, parent_no FROM Personal";

        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(query);

            System.out.println("\n------------------------------------------");
            System.out.printf("| %-15s | %-30s | %-15s |\n", "Phone Number", "Email", "Parent Phone");
            System.out.println("------------------------------------------");

            while (rs.next()) {
                System.out.printf("| %-15s | %-30s | %-15s |\n",
                        rs.getString("phone_no"),
                        rs.getString("email"),
                        rs.getString("parent_no"));
            }
            System.out.println("------------------------------------------");

        } catch (SQLException e) {
            System.out.println("Error viewing personal records: " + e.getMessage());
        }
    }

    // Check if a personal record exists by phone number
    public boolean getPersonalByPhoneNo(String phoneNo) {
        String query = "SELECT 1 FROM Personal WHERE phone_no = ?";

        try {
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setString(1, phoneNo);
            ResultSet rs = ps.executeQuery();
            return rs.next();

        } catch (SQLException e) {
            System.out.println("Error checking phone number: " + e.getMessage());
            return false;
        }
    }
}