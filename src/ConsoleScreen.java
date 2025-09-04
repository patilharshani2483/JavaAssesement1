//Make Sure each business logic is denoted with appropriate comments and make your code interactive and represent clean and clear output on your console screen
import java.util.Scanner;
class Courseee 
{
    int id;
    String name;
    double fees;
    String duration;
    String detail;
}


public class ConsoleScreen
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        Courseee[] courses = new Courseee[50]; 
        int count = 0; 
        int choice;

        do {
            System.out.println("\n========== Course Management System ==========");
            System.out.println("1. Add Course");
            System.out.println("2. View Courses");
            System.out.println("3. Search Course");
            System.out.println("4. Edit Course");
            System.out.println("5. Delete Course");
            System.out.println("6. Exit");
            System.out.print("👉 Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) 
            {
                case 1:
                    if (count < courses.length) 
                    {
                        Courseee c = new Courseee();
                        System.out.print("Enter Course ID: ");
                        c.id = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter Course Name: ");
                        c.name = sc.nextLine();
                        System.out.print("Enter Course Fees: ");
                        c.fees = sc.nextDouble();
                        sc.nextLine();
                        System.out.print("Enter Course Duration: ");
                        c.duration = sc.nextLine();
                        System.out.print("Enter Course Detail: ");
                        c.detail = sc.nextLine();

                        courses[count] = c;
                        count++;
                        System.out.println("Course added successfully!");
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
                        System.out.println("\n--- List of Courses ---");
                        for (int i = 0; i < count; i++) 
                        {
                            System.out.println("ID: " + courses[i].id +
                                    " | Name: " + courses[i].name +
                                    " | Fees: " + courses[i].fees +
                                    " | Duration: " + courses[i].duration +
                                    " | Detail: " + courses[i].detail);
                        }
                    }
                    break;

                case 3:
                    // ===== Search Course =====
                    if (count == 0) {
                        System.out.println("No courses to search.");
                    }
                    else
                    {
                        System.out.print("Enter Course ID to search: ");
                        int searchId = sc.nextInt();
                        boolean found = false;

                        for (int i = 0; i < count; i++) 
                        {
                            if (courses[i].id == searchId) {
                                System.out.println("Course Found!");
                                System.out.println("ID: " + courses[i].id);
                                System.out.println("Name: " + courses[i].name);
                                System.out.println("Fees: " + courses[i].fees);
                                System.out.println("Duration: " + courses[i].duration);
                                System.out.println("Detail: " + courses[i].detail);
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
                    // ===== Edit Course =====
                    if (count == 0) 
                    {
                        System.out.println("No courses available to edit.");
                    }
                    else 
                    {
                        System.out.print("Enter Course ID to edit: ");
                        int editId = sc.nextInt();
                        sc.nextLine();
                        boolean updated = false;

                        for (int i = 0; i < count; i++)
                        {
                            if (courses[i].id == editId) 
                            {
                                System.out.print("Enter New Course Name: ");
                                courses[i].name = sc.nextLine();
                                System.out.print("Enter New Course Fees: ");
                                courses[i].fees = sc.nextDouble();
                                sc.nextLine();
                                System.out.print("Enter New Course Duration: ");
                                courses[i].duration = sc.nextLine();
                                System.out.print("Enter New Course Detail: ");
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
                    // ===== Delete Course =====
                    if (count == 0) 
                    {
                        System.out.println("No courses available to delete.");
                    }
                    else
                    {
                        System.out.print("Enter Course ID to delete: ");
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
