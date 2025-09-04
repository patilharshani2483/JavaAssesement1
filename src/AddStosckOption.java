///when user select Add Stock option then it will display following menu
import java.util.Scanner;

class Course1 
{
    int id;
    String name;
    double fees;
    String duration;
    String detail;
}

public class AddStosckOption 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        Course1[] courses = new Course1[50]; 
        int count = 0; 
        int choice;

        do {
            System.out.println("\n[========== Course Management System ==========]");
            System.out.println("1. Add Course");
            System.out.println("2. View Courses");
            System.out.println("3. Search Course");
            System.out.println("4. Edit Course");
            System.out.println("5. Delete Course");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) 
            {
                case 1:
                    if (count < courses.length) 
                    {
                        Course1 c = new Course1();

                        System.out.println("\n[===== Add New Course =====]");
                        System.out.print("Course ID: ");
                        c.id = sc.nextInt();
                        sc.nextLine(); 

                        System.out.print("Course Name: ");
                        c.name = sc.nextLine();

                        System.out.print("Course Fees: ");
                        c.fees = sc.nextDouble();
                        sc.nextLine();

                        System.out.print("Course Duration: ");
                        c.duration = sc.nextLine();

                        System.out.print("Course Detail: ");
                        c.detail = sc.nextLine();

                        courses[count] = c;  
                        count++;
                        System.out.println("Course added successfully!");
                        System.out.println("Redirecting to main menu...");
                    } 
                    else 
                    {
                        System.out.println("Storage full, cannot add more courses!");
                    }
                    break;
                    
                case 2:
                    if (count == 0) 
                    {
                        System.out.println("No courses available.");
                    }
                    else
                    {
                        System.out.println("\n[===== List of Courses =====]");
                        for (int i = 0; i < count; i++) 
                        {
                            System.out.println("Course ID: " + courses[i].id);
                            System.out.println("Course Name: " + courses[i].name);
                            System.out.println("Course Fees: " + courses[i].fees);
                            System.out.println("Course Duration: " + courses[i].duration);
                            System.out.println("Course Detail: " + courses[i].detail);
                            System.out.println("-----------------------------");
                        }
                    }
                    break;

                case 3:
                    if (count == 0)
                    {
                        System.out.println("No courses to search.");
                    }
                    else
                    {
                        System.out.print("Enter Course ID to search: ");
                        int searchId = sc.nextInt();
                        boolean found = false;

                        for (int i = 0; i < count; i++)
                        {
                            if (courses[i].id == searchId) 
                            {
                                System.out.println("\nCourse Found!");
                                System.out.println("Course ID: " + courses[i].id);
                                System.out.println("Course Name: " + courses[i].name);
                                System.out.println("Course Fees: " + courses[i].fees);
                                System.out.println("Course Duration: " + courses[i].duration);
                                System.out.println("Course Detail: " + courses[i].detail);
                                found = true;
                                break;
                            }
                        }
                        if (!found) 
                        {
                            System.out.println("Course not found!");
                        }
                    }
                    break;

                case 4:
                    if (count == 0) 
                    {
                        System.out.println("No courses available to edit.");
                    } 
                    else
                    {
                        System.out.print("Course ID For Edit: ");
                        int editId = sc.nextInt();
                        sc.nextLine();
                        boolean updated = false;

                        for (int i = 0; i < count; i++)
                        {
                            if (courses[i].id == editId) 
                            {
                                System.out.println("\n[----- Edit Course -----]");
                                System.out.print("New Course Name: ");
                                courses[i].name = sc.nextLine();
                                System.out.print("New Course Fees: ");
                                courses[i].fees = sc.nextDouble();
                                sc.nextLine();
                                System.out.print("New Course Duration: ");
                                courses[i].duration = sc.nextLine();
                                System.out.print("New Course Detail: ");
                                courses[i].detail = sc.nextLine();

                                System.out.println("Course updated successfully!");
                                updated = true;
                                break;
                            }
                        }
                        if (!updated)
                        {
                            System.out.println("Course not found!");
                        }
                    }
                    break;

                case 5:
                    if (count == 0) 
                    {
                        System.out.println("No courses available to delete.");
                    }
                    else
                    {
                        System.out.print("Course ID For Delete: ");
                        int deleteId = sc.nextInt();
                        boolean deleted = false;

                        for (int i = 0; i < count; i++) 
                        {
                            if (courses[i].id == deleteId) 
                            {
                                for (int j = i; j < count - 1; j++) 
                                {
                                    courses[j] = courses[j + 1];
                                }
                                count--;
                                System.out.println("Course deleted successfully!");
                                deleted = true;
                                break;
                            }
                        }
                        if (!deleted)
                        {
                            System.out.println("Course not found!");
                        }
                    }
                    break;

                case 6:
                    System.out.println("Exiting... Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 6);

        sc.close();
    }
}
