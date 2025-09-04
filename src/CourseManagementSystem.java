//Write a program to demonstrate the console based course management system.

import java.util.ArrayList;
import java.util.Scanner;

class Course
{
    int id;
    String name;
    String instructor;

    public Course(int id, String name, String instructor)
    {
        this.id = id;
        this.name = name;
        this.instructor = instructor;
    }

    @Override
    public String toString() 
    {
        return "Course ID: " + id + ", Name: " + name + ", Instructor: " + instructor;
    }
}

public class CourseManagementSystem 
{
    static ArrayList<Course> courses = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args)
    {
        int choice;

        do {
            System.out.println("\n[===== Course Management System =====]");
            System.out.println("1. Add Course");
            System.out.println("2. View Courses");
            System.out.println("3. Delete Course");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice)
            {
                case 1:
                    addCourse();
                    break;
                case 2:
                    viewCourses();
                    break;
                case 3:
                    deleteCourse();
                    break;
                case 4:
                    System.out.println("Exiting... Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 4);
    }

    // Add a new course
    static void addCourse()
    {
        System.out.print("Enter Course ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Course Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Instructor Name: ");
        String instructor = sc.nextLine();

        courses.add(new Course(id, name, instructor));
        System.out.println("Course added successfully!");
    }

    // View all courses
    static void viewCourses() 
    {
        if (courses.isEmpty())
        {
            System.out.println("No courses available.");
        }
        else
        {
            System.out.println("\n[--- List of Courses ---]");
            for (Course c : courses) {
                System.out.println(c);
            }
        }
    }

    // Delete a course
    static void deleteCourse() 
    {
        System.out.print("Enter Course ID to delete: ");
        int id = sc.nextInt();
        sc.nextLine();

        Course toRemove = null;
        for (Course c : courses) 
        {
            if (c.id == id)
            {
                toRemove = c;
                break;
            }
        }
        if (toRemove != null) 
        {
            courses.remove(toRemove);
            System.out.println("Course deleted successfully!");
        }
        else
        {
            System.out.println("Course not found!");
        }
    }
}
