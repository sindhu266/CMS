package CollegeDB;

import java.sql.*;
import java.util.Scanner;

public class Student {
	private Connection connection;
    private Scanner scanner;

    public Student(Connection connection, Scanner scanner) {
        this.connection = connection;
        this.scanner = scanner;
    }

    // Add a new student
    public void addStudent() {
        try {
            System.out.print("Enter Student ID: ");
            String id = scanner.nextLine();

            // Prevent duplicate student
            if (getStudentById(id)) {
                System.out.println("Student with ID " + id + " already exists.");
                return;
            }

            System.out.print("Enter Name: ");
            String name = scanner.nextLine();

            System.out.print("Enter Department: ");
            String department = scanner.nextLine();

            System.out.print("Enter Total Fee: ");
            double totalFee = Double.parseDouble(scanner.nextLine());

            System.out.print("Enter Paid Fee: ");
            double paidFee = Double.parseDouble(scanner.nextLine());

            double dueFee = totalFee - paidFee;

            System.out.print("Enter Paid Date (YYYY-MM-DD): ");
            String paidDate = scanner.nextLine();

            String feeStatus = (dueFee == 0) ? "Paid" : "Due";

            // Academic details
            System.out.print("Enter Subject: ");
            String subject = scanner.nextLine();

            System.out.print("Enter Credits: ");
            int credits = Integer.parseInt(scanner.nextLine());

            System.out.print("Enter Grade: ");
            String grade = scanner.nextLine();

            System.out.print("Enter Total Marks: ");
            int totalMarks = Integer.parseInt(scanner.nextLine());

            System.out.print("Enter Result Status (Pass/Fail): ");
            String resultStatus = scanner.nextLine();

            // Personal details
            System.out.print("Enter Phone Number: ");
            String phoneNo = scanner.nextLine();

            System.out.print("Enter Email: ");
            String email = scanner.nextLine();

            System.out.print("Enter Parent Phone Number: ");
            String parentNo = scanner.nextLine();

            String query = "INSERT INTO Student " +
                    "(id, name, department, attendance, marks, total_fee, paid_fee, due_fee, paid_date, fee_status, " +
                    "subject, credits, grade, total_marks, result_status, phone_no, email, parent_no) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = connection.prepareStatement(query);
            ps.setString(1, id);
            ps.setString(2, name);
            ps.setString(3, department);
            ps.setString(4, "Not Marked"); // default attendance
            ps.setInt(5, 0);               // default marks
            ps.setDouble(6, totalFee);
            ps.setDouble(7, paidFee);
            ps.setDouble(8, dueFee);
            ps.setString(9, paidDate);
            ps.setString(10, feeStatus);
            ps.setString(11, subject);
            ps.setInt(12, credits);
            ps.setString(13, grade);
            ps.setInt(14, totalMarks);
            ps.setString(15, resultStatus);
            ps.setString(16, phoneNo);
            ps.setString(17, email);
            ps.setString(18, parentNo);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Student added successfully!");
            } else {
                System.out.println("Failed to add student.");
            }

        } catch (SQLException e) {
            System.out.println("Error adding student: " + e.getMessage());
        }
    }

    // View all students
    public void viewStudents() {
        try {
            String query = "SELECT * FROM Student";
            Statement st = connection.createStatement();
            ResultSet rs = st.executeQuery(query);

            System.out.printf("%-5s %-15s %-10s %-12s %-10s %-10s %-10s %-10s %-12s %-10s %-10s %-8s %-8s %-12s %-10s %-12s %-20s %-12s%n",
                    "ID", "Name", "Dept", "Attendance", "Marks", "TotalFee", "PaidFee", "DueFee", "PaidDate", "FeeStatus",
                    "Subject", "Credits", "Grade", "TotalMarks", "Result", "Phone", "Email", "ParentNo");

            while (rs.next()) {
                System.out.printf("%-5s %-15s %-10s %-12s %-10d %-10.2f %-10.2f %-10.2f %-12s %-10s %-10s %-8d %-8s %-12d %-10s %-12s %-20s %-12s%n",
                        rs.getString("id"), rs.getString("name"), rs.getString("department"),
                        rs.getString("attendance"), rs.getInt("marks"), rs.getDouble("total_fee"),
                        rs.getDouble("paid_fee"), rs.getDouble("due_fee"), rs.getString("paid_date"),
                        rs.getString("fee_status"), rs.getString("subject"), rs.getInt("credits"),
                        rs.getString("grade"), rs.getInt("total_marks"), rs.getString("result_status"),
                        rs.getString("phone_no"), rs.getString("email"), rs.getString("parent_no"));
            }

        } catch (SQLException e) {
            System.out.println("Error viewing students: " + e.getMessage());
        }
    }

    // Get student by ID
    public boolean getStudentById(String id) {
        try {
            String query = "SELECT * FROM Student WHERE id = ?";
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setString(1, id);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            System.out.println("Error fetching student: " + e.getMessage());
            return false;
        }
    }
}