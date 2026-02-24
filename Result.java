package CollegeDB;
import java.sql.*;
import java.util.Scanner;

public class Result {
	private Connection connection;
    private Scanner scanner;
    private Student student;

    public Result(Connection connection, Scanner scanner, Student student) {
        this.connection = connection;
        this.scanner = scanner;
        this.student = student;
    }

    // Method to calculate grade based on percentage
    private String calculateGrade(int marks, int totalMarks) {
        double percentage = (marks * 100.0) / totalMarks;

        if (percentage >= 90) return "A+";
        else if (percentage >= 80) return "A";
        else if (percentage >= 70) return "B";
        else if (percentage >= 60) return "C";
        else if (percentage >= 50) return "D";
        else return "F";
    }

    public void updateResult() {
        try {
            System.out.print("Enter Student ID: ");
            String id = scanner.nextLine();

            if (!student.getStudentById(id)) {
                System.out.println("Student not found!");
                return;
            }

            System.out.print("Enter Subject: ");
            String subject = scanner.nextLine();

            System.out.print("Enter Marks Obtained: ");
            int marks = Integer.parseInt(scanner.nextLine());

            System.out.print("Enter Credits: ");
            int credits = Integer.parseInt(scanner.nextLine());

            System.out.print("Enter Total Marks: ");
            int totalMarks = Integer.parseInt(scanner.nextLine());

            String resultStatus = (marks >= (totalMarks * 0.4)) ? "Pass" : "Fail";

            String grade = calculateGrade(marks, totalMarks);

            String updateQuery = "UPDATE Student SET subject = ?, marks = ?, credits = ?, total_marks = ?, " +
                                 "result_status = ?, grade = ? WHERE id = ?";

            PreparedStatement updatePs = connection.prepareStatement(updateQuery);
            updatePs.setString(1, subject);
            updatePs.setInt(2, marks);
            updatePs.setInt(3, credits);
            updatePs.setInt(4, totalMarks);
            updatePs.setString(5, resultStatus);
            updatePs.setString(6, grade);
            updatePs.setString(7, id);

            int rows = updatePs.executeUpdate();
            if (rows > 0) {
                System.out.println("Result updated successfully!");
            } else {
                System.out.println("Failed to update result.");
            }

        } catch (SQLException e) {
            System.out.println("Error updating result: " + e.getMessage());
        }
    }
}