package CollegeDB;
import java.sql.*;
import java.util.Scanner;



public class Department {
	private Connection connection;
    private Scanner scanner;

    public Department(Connection connection, Scanner scanner) {
        this.connection = connection;
        this.scanner = scanner;
    }

    public void addDepartment() {
        try {
            System.out.print("Enter Department Name: ");
            String deptName = scanner.nextLine();
            if (departmentExists(deptName)) {
                System.out.println("Department '" + deptName + "' already exists.");
                return;
            }

            String query = "INSERT INTO Departments (dept_name) VALUES (?)";
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setString(1, deptName);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Department added successfully!");
            } else {
                System.out.println("Failed to add department!");
            }
        } catch (SQLException e) {
            System.out.println("Error adding department: " + e.getMessage());
        }
    }

    public void viewDepartments() {
        String query = "SELECT dept_id, dept_name FROM Departments";

        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(query);

            System.out.println("\n------------------------------");
            System.out.printf("| %-10s | %-20s |\n", "Dept ID", "Department Name");
            System.out.println("------------------------------");

            while (rs.next()) {
                int id = rs.getInt("dept_id");
                String name = rs.getString("dept_name");
                System.out.printf("| %-10d | %-20s |\n", id, name);
            }

            System.out.println("------------------------------");

        } catch (SQLException e) {
            System.out.println("Error viewing departments: " + e.getMessage());
        }
    }

    private boolean departmentExists(String deptName) {
        String query = "SELECT 1 FROM Departments WHERE dept_name = ?";
        try {
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setString(1, deptName);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            System.out.println("Error checking department existence: " + e.getMessage());
            return false;
        }
    }
}
