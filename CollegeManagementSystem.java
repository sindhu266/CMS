package CollegeDB;
import java.sql.*; 
import java.util.Scanner;

public class CollegeManagementSystem {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        Connection con = null;

        try {
            con = DBConnection.getConnection();

            Department department = new Department(con, sc);
            Student student = new Student(con, sc);
            Faculty faculty = new Faculty(con, sc);
            Attendance attendance = new Attendance(con, sc, student);
            Fee fee = new Fee(con, sc, student);
            Result result = new Result(con, sc, student);

            while (true) {
                System.out.println("\n---- College Management System ----");
                System.out.println("1. Departments");
                System.out.println("2. Add Student");
                System.out.println("3. Add Faculty");
                System.out.println("4. View Students");
                System.out.println("5. View Faculty");
                System.out.println("6. Attendance");
                System.out.println("7. Fee");
                System.out.println("8. Result");
                System.out.println("9. Exit");
                System.out.print("Enter your choice: ");

                String input = sc.nextLine();
                int choice;

                try {
                    choice = Integer.parseInt(input);
                } catch (NumberFormatException e) {
                    System.out.println("Please enter a valid number!");
                    continue;
                }

                switch (choice) {
                    case 1:
                        System.out.println("1. Add Department");
                        System.out.println("2. View Departments");
                        System.out.print("Enter your choice: ");
                        String deptChoice = sc.nextLine();
                        if ("1".equals(deptChoice)) {
                            department.addDepartment();
                        } else if ("2".equals(deptChoice)) {
                            department.viewDepartments();
                        } else {
                            System.out.println("Invalid choice");
                        }
                        break;
                    case 2:
                        student.addStudent();
                        break;
                    case 3:
                        faculty.addFaculty();
                        break;
                    case 4:
                        student.viewStudents();
                        break;
                    case 5:
                        faculty.viewFaculty();
                        break;
                    case 6:
                        attendance.markAttendance();
                        break;
                    case 7:
                        fee.updateFee();
                        break;
                    case 8:
                        result.updateResult();
                        break;
                    case 9:
                        System.out.println("Exiting... Bye!");
                        sc.close();
                        if (con != null) con.close();
                        System.exit(0);
                    default:
                        System.out.println("Invalid choice! Try again.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Database connection error: " + e.getMessage());
        } finally {
            try {
                if (con != null && !con.isClosed()) con.close();
            } catch (SQLException ignored) {}
            sc.close();
        }
    }
}