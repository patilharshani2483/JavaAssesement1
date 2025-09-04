//Enter all the information that you want to change and after hitting enter all the information will be edited in to the table
import java.util.ArrayList;
import java.util.Scanner;

class Course6
{
    int id;
    String name;
    double fees;
    String duration;
    String detail;

    public Course6(int id, String name, double fees, String duration, String detail) 
    {
        this.id = id;
        this.name = name;
        this.fees = fees;
        this.duration = duration;
        this.detail = detail;
    }

    @Override
    public String toString() 
    {
        return "Course ID: " + id + ", Name: " + name + ", Fees: " + fees +
               ", Duration: " + duration + ", Detail: " + detail;
    }
}

public class CourseMangement
{
    static ArrayList<Course6> courses = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) 
    {
        showMainMenu();  
    }

    // Display main menu
    public static void showMainMenu() 
    {
        int choice;
        do {
            System.out.println("\n===== Main Menu =====");
            System.out.println("1. Add Course");
            System.out.println("2. View Courses");
            System.out.println("3. Search Course");
            System.out.println("4. Edit Course");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch(choice) 
            {
                case 1:
                    addCourse();
                    break;
                case 2:
                    viewCourses();
                    break;
                case 3:
                    searchCourse();
                    break;
                case 4:
                    editCourse();
                    break;
                case 5:
                    System.out.println("Exiting... Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } while(choice != 5);
    }

    // Add new course
    public static void addCourse() 
    {
        System.out.println("\n----- Add Course -----");
        System.out.print("Course ID: ");
        int id = sc.nextInt();
        sc.nextLine(); // consume newline
        System.out.print("Course Name: ");
        String name = sc.nextLine();
        System.out.print("Course Fees: ");
        double fees = sc.nextDouble();
        sc.nextLine(); // consume newline
        System.out.print("Course Duration: ");
        String duration = sc.nextLine();
        System.out.print("Course Detail: ");
        String detail = sc.nextLine();

        courses.add(new Course6(id, name, fees, duration, detail));
        System.out.println("Course added successfully!");
    }

    // View all courses
    public static void viewCourses() 
    {
        System.out.println("\n----- All Courses -----");
        if(courses.isEmpty())
        {
            System.out.println("No courses available.");
        }
        else
        {
            for(Course6 c : courses) 
            {
                System.out.println(c); // Print each course
            }
        }
    }

    // Search a course by ID
    public static void searchCourse() 
    {
        System.out.println("\n----- Search Course -----");
        System.out.print("Enter Course ID to search: ");
        int searchId = sc.nextInt();
        sc.nextLine(); // consume newline

        boolean found = false;
        for(Course6 c : courses)
        {
            if(c.id == searchId) 
            {
                System.out.println("Course Found:");
                System.out.println(c);
                found = true;
                break;
            }
        }
        if(!found) 
        {
            System.out.println("Course not found!");
        }
    }

    // Edit a course by ID
    public static void editCourse() 
    {
        System.out.println("\n----- Edit Course -----");
        System.out.print("Course ID For Edit: ");
        int editId = sc.nextInt();
        sc.nextLine(); // consume newline

        boolean found = false;
        for(Course6 c : courses) 
        {
            if(c.id == editId) 
            {
                System.out.println("Enter new Course Name:");
                c.name = sc.nextLine();
                System.out.println("Enter new Course Fees:");
                c.fees = sc.nextDouble();
                sc.nextLine(); // consume newline
                System.out.println("Enter new Course Duration:");
                c.duration = sc.nextLine();
                System.out.println("Enter new Course Detail:");
                c.detail = sc.nextLine();

                System.out.println("Course updated successfully!");
                found = true;
                break;
            }
        }
        if(!found)
        {
            System.out.println("Course not found!");
        }
    }
}
