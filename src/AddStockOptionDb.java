// When User fill up this form and hit enter course will be stored in a table named course
import java.sql.*;
import java.util.Scanner;

public class AddStockOptionDb 
{

    static final String DB_URL = "jdbc:mysql://localhost:3306/java";
    static final String USER = "root";
    static final String PASS = "admin";

    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n[=== Course Management System ===]");
            System.out.println("1. Add Course");
            System.out.println("2. View Courses");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) 
            {
                case 1:
                    addCourse(sc);
                    break;

                case 2:
                    viewCourses();
                    break;

                case 3:
                    System.out.println("Exiting... Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 3);

        sc.close();
    }

    // Add new course
    public static void addCourse(Scanner sc) 
    {
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS)) 
        {
            System.out.println("\n[--- Add New Course ---]");
            System.out.print("Course ID: ");
            int id = sc.nextInt();
            sc.nextLine(); 

            System.out.print("Course Name: ");
            String name = sc.nextLine();

            System.out.print("Course Fees: ");
            double fees = sc.nextDouble();
            sc.nextLine();

            System.out.print("Course Duration: ");
            String duration = sc.nextLine();

            System.out.print("Course Detail: ");
            String detail = sc.nextLine();

            String sql = "insert into course (id, name, fees, duration, detail) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setDouble(3, fees);
            ps.setString(4, duration);
            ps.setString(5, detail);

            int rows = ps.executeUpdate();
            if (rows > 0) 
            {
                System.out.println("Course added successfully!");
            } 
            
            else
            {
                System.out.println("Failed to add course.");
            }

        } catch (SQLIntegrityConstraintViolationException e) 
        {
            System.out.println("Course ID already exists. Try another ID.");
        } catch (SQLException e) 
        {
            e.printStackTrace();
        }
    }

    // View all courses
    public static void viewCourses() 
    {
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS)) 
        {
            String sql = "SELECT * FROM course";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            System.out.println("\n[--- All Courses ---]");
            while (rs.next()) 
            {
                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Fees: " + rs.getDouble("fees"));
                System.out.println("Duration: " + rs.getString("duration"));
                System.out.println("Detail: " + rs.getString("detail"));
                System.out.println("---------------------------");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
