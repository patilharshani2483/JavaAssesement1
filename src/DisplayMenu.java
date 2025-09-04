//Execution of the code following menu must be displayed.
import java.util.Scanner;

 public class DisplayMenu
 {
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        int[] id = new int[10];
        String[] name = new String[10];
        String[] course = new String[10];
        int count = 0;

        int choice;
        do {
            System.out.println("\n[=== Course Management System ===]");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice)
            {
                case 1:
                    if (count < 10) 
                    {
                        System.out.print("Enter Student ID: ");
                        id[count] = sc.nextInt();
                        sc.nextLine(); // clear buffer
                        System.out.print("Enter Student Name: ");
                        name[count] = sc.nextLine();
                        System.out.print("Enter Course: ");
                        course[count] = sc.nextLine();
                        count++;
                        System.out.println("Student Added!");
                    } 
                    else 
                    {
                        System.out.println("Student list is full!");
                    }
                    break;

                case 2:
                    if (count == 0)
                    {
                        System.out.println("No students to display.");
                    } 
                    else
                    {
                        System.out.println("\n[--- Student List ---]");
                        for (int i = 0; i < count; i++) 
                        {
                            System.out.println("ID: " + id[i] + ", Name: " + name[i] + ", Course: " + course[i]);
                        }
                    }
                    break;

                case 3:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }
        while (choice != 3);

        sc.close();
    }
}

