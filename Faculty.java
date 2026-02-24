package CollegeDB;
import java.sql.*;
import java.util.Scanner;

public class Faculty {
	 private Connection connection;
	    private Scanner scanner;

	    public Faculty(Connection connection, Scanner scanner) {
	        this.connection = connection;
	        this.scanner = scanner;
	    }

	    // Add new faculty
	    public void addFaculty() {
	        try {
	            System.out.print("Enter Faculty Name: ");
	            String facultyName = scanner.nextLine();

	            System.out.print("Enter Department Name: ");
	            String department = scanner.nextLine();

	            System.out.print("Enter Designation: ");
	            String designation = scanner.nextLine();

	            String query = "INSERT INTO Faculty (faculty_name, department, designation) VALUES (?, ?, ?)";
	            PreparedStatement ps = connection.prepareStatement(query);
	            ps.setString(1, facultyName);
	            ps.setString(2, department);
	            ps.setString(3, designation);

	            int rows = ps.executeUpdate();
	            if (rows > 0) {
	                System.out.println("Faculty added successfully!");
	            } else {
	                System.out.println("Failed to add faculty!");
	            }
	        } catch (SQLException e) {
	            System.out.println("Error adding faculty: " + e.getMessage());
	        }
	    }

	    // View faculty records with columns in requested order
	    public void viewFaculty() {
	        String query = "SELECT faculty_id, faculty_name, department, designation FROM Faculty";

	        try {
	            Statement stmt = connection.createStatement();
	            ResultSet rs = stmt.executeQuery(query);

	            System.out.println("\n-------------------------------------------------------------");
	            System.out.printf("| %-10s | %-20s | %-20s | %-15s |\n", 
	                "Faculty ID", "Faculty Name", "Department", "Designation");
	            System.out.println("-------------------------------------------------------------");

	            while (rs.next()) {
	                int id = rs.getInt("faculty_id");
	                String facultyName = rs.getString("faculty_name");
	                String department = rs.getString("department");
	                String designation = rs.getString("designation");

	                System.out.printf("| %-10d | %-20s | %-20s | %-15s |\n",
	                        id, safeString(facultyName), safeString(department), safeString(designation));
	            }

	            System.out.println("-------------------------------------------------------------");

	        } catch (SQLException e) {
	            System.out.println("Error viewing faculty: " + e.getMessage());
	        }
	    }

	    private String safeString(String s) {
	        return (s == null) ? "" : s;
	    }
	}