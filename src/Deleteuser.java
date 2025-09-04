//Last if user want to delete the particular course the again it will ask for course id,if course id is correct then that data will be removed from the table 
import java.util.ArrayList;
import java.util.Scanner;

class Course7 
{
    int id;
    String name;
    double fees;
    String duration;
    String detail;

    public Course7(int id, String name, double fees, String duration, String detail) 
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

public class Deleteuser
{
    static ArrayList<Course7> courses = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) 
    {
        showMainMenu();  
    }

    public static void showMainMenu()
    {
        int choice;
        do {
            System.out.println("\n[===== Main Menu =====]");
            System.out.println("1. Add Course");
            System.out.println("2. View Courses");
            System.out.println("3. Search Course");
            System.out.println("4. Edit Course");
            System.out.println("5. Delete Course");
            System.out.println("6. Exit");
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
                    editCourse();
                    break;
                case 5:
                    deleteCourse();
                    break;
                case 6:
                    System.out.println("Exiting... Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } while(choice != 6);
    }

    // Add new course
    public static void addCourse() 
    {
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

        courses.add(new Course7(id, name, fees, duration, detail));
        System.out.println("Course added successfully!");
    }

    // View all courses
    public static void viewCourses() 
    {
        System.out.println("\n[----- All Courses -----]");
        if(courses.isEmpty()) 
        {
            System.out.println("No courses available.");
        }
        else
        {
            for(Course7 c : courses) 
            {
                System.out.println(c);
            }
        }
    }

    // Search a course by ID
    public static void searchCourse()
    {
        System.out.println("\n[----- Search Course -----]");
        System.out.print("Enter Course ID to search: ");
        int searchId = sc.nextInt();
        sc.nextLine(); // consume newline

        boolean found = false;
        for(Course7 c : courses) 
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
        System.out.println("\n[----- Edit Course -----]");
        System.out.print("Course ID For Edit: ");
        int editId = sc.nextInt();
        sc.nextLine(); 

        boolean found = false;
        for(Course7 c : courses)
        {
            if(c.id == editId)
            {
                System.out.println("Enter new Course Name:");
                c.name = sc.nextLine();
                System.out.println("Enter new Course Fees:");
                c.fees = sc.nextDouble();
                sc.nextLine(); 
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

    // Delete a course by ID
    public static void deleteCourse()
    {
        System.out.println("\n----- Delete Course -----");
        System.out.print("Course ID For Delete: ");
        int deleteId = sc.nextInt();
        sc.nextLine(); 

        boolean found = false;
        for(int i = 0; i < courses.size(); i++) 
        {
            if(courses.get(i).id == deleteId) 
            {
                courses.remove(i);
                System.out.println("Course deleted successfully!");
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
