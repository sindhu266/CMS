package CollegeDB;
import java.sql.*;
import java.util.Scanner;

public class Attendance {
	private Connection connection;
    private Scanner scanner;
    private Student student;
    public Attendance(Connection connection, Scanner scanner, Student student) {
        this.connection = connection;
        this.scanner = scanner;
        this.student = student;
    }
    public void markAttendance() {
        try {
            System.out.print("Enter Student ID: ");
            String studentId = scanner.nextLine();

            if (!student.getStudentById(studentId)) {
                System.out.println("Student with ID " + studentId + " not found!");
                return;
            }

            System.out.print("Enter Attendance : ");
            String attendanceValue = scanner.nextLine();

            String updateQuery = "UPDATE Student SET attendance = ? WHERE id = ?";

            try (PreparedStatement ps = connection.prepareStatement(updateQuery)) {
                ps.setString(1, attendanceValue);
                ps.setString(2, studentId);

                int updatedRows = ps.executeUpdate();

                if (updatedRows > 0) {
                    System.out.println("Attendance updated successfully.");
                } else {
                    System.out.println("Failed to update attendance.");
                }
            }
        } catch (SQLException e) {
            System.out.println("Error updating attendance: " + e.getMessage());
        }
    }
}