//If user select search course option then, user will be asked to enter course id for searching
import java.util.ArrayList;
import java.util.Scanner;

class Course4 
{
    int id;
    String name;
    double fees;
    String duration;
    String detail;

    public Course4(int id, String name, double fees, String duration, String detail)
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

public class SelectSerachCourseOption 
{
    static ArrayList<Course4> courses = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args)
    {
        showMainMenu();  
    }

    // Method to display main menu
    public static void showMainMenu() 
    {
        int choice;
        do {
            System.out.println("\n[===== Main Menu =====]");
            System.out.println("1. Add Course");
            System.out.println("2. View Courses");
            System.out.println("3. Search Course");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); 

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
                    System.out.println("Exiting... Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } while(choice != 4);
    }

    //  add a new course
    public static void addCourse() {
        System.out.println("\n[----- Add Course -----]");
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

        courses.add(new Course4(id, name, fees, duration, detail));
        System.out.println("Course added successfully!");
    }

    //  view all courses
    public static void viewCourses() {
        System.out.println("\n[----- All Courses -----]");
        if(courses.isEmpty()) 
        {
            System.out.println("No courses available.");
        }
        else
        {
            for(Course4 c : courses)
            {
                System.out.println(c); 
            }
        }
    }

    //  search a course by ID
    public static void searchCourse() 
    {
        System.out.println("\n[----- Search Course -----]");
        System.out.print("Enter Course ID to search: ");
        int searchId = sc.nextInt();
        sc.nextLine(); 

        boolean found = false;
        for(Course4 c : courses)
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
}
