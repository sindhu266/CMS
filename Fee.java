package CollegeDB;
import java.sql.*;
import java.util.Scanner;

public class Fee {
	 private Connection connection;
	    private Scanner scanner;
	    private Student student;

	    public Fee(Connection connection, Scanner scanner, Student student) {
	        this.connection = connection;
	        this.scanner = scanner;
	        this.student = student;
	    }

	    public void updateFee() {
	        try {
	            System.out.print("Enter Student ID: ");
	            String id = scanner.nextLine();

	            // Check if student exists
	            if (!student.getStudentById(id)) {
	                System.out.println("Student not found!");
	                return;
	            }

	            // Get total fee
	            System.out.print("Enter Total Fee Amount: ");
	            int totalFee = scanner.nextInt();

	            // Get paid fee
	            System.out.print("Enter Paid Fee Amount: ");
	            int paidFee = scanner.nextInt();
	            scanner.nextLine(); // consume newline

	            // Get paid date
	            System.out.print("Enter Paid Date (YYYY-MM-DD): ");
	            String paidDateStr = scanner.nextLine();

	            // Convert to java.sql.Date
	            java.sql.Date paidDate;
	            try {
	                paidDate = java.sql.Date.valueOf(paidDateStr);
	            } catch (IllegalArgumentException e) {
	                System.out.println("Invalid date format. Please use YYYY-MM-DD.");
	                return;
	            }

	            // Calculate due fee
	            int dueFee = totalFee - paidFee;
	            if (dueFee < 0) {
	                System.out.println("Paid fee cannot be greater than total fee!");
	                return;
	            }

	            // Determine fee status
	            String feeStatus = (dueFee == 0) ? "Paid" : "Unpaid";

	            // Update Student table including paid_date
	            String query = "UPDATE Student SET total_fee = ?, paid_fee = ?, due_fee = ?, fee_status = ?, paid_date = ? WHERE id = ?";
	            PreparedStatement ps = connection.prepareStatement(query);
	            ps.setInt(1, totalFee);
	            ps.setInt(2, paidFee);
	            ps.setInt(3, dueFee);
	            ps.setString(4, feeStatus);
	            ps.setDate(5, paidDate);
	            ps.setString(6, id);

	            int rows = ps.executeUpdate();
	            if (rows > 0) {
	                System.out.println("Fee updated successfully!");
	                System.out.println("Due Fee: " + dueFee);
	                System.out.println("Fee Status: " + feeStatus);
	                System.out.println("Paid Date: " + paidDate);
	            } else {
	                System.out.println("Failed to update fee.");
	            }

	        } catch (SQLException e) {
	            System.out.println("Error updating fee: " + e.getMessage());
	        }
	    }
	}