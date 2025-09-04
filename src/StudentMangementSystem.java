//Prepare demonstration of console based crud operations with student management systemunder software development principles
import java.util.ArrayList;
import java.util.Scanner;

class Student
{
	private int id;
	private String name;
	private int age;
	private String course;
	
	
	
	public Student(int id,String name,int age,String course)
	{
		this.id=id;
		this.name=name;
		this.age=age;
		this.course=course;	
	}
	
	
	//getter and setter
	
	public int getId() {return id;}
	public void setName(String name) {this.name=name;}
	public void setAge(int age) {this.age=age;}
	public void setCourse(String course) {this.course=course;}
	
	
	
	@Override
	public String toString()
	{
		
        return "ID: " + id + ", Name: " + name + ", Age: " + age + ", Course: " + course;

		
		
	}
	
}
public class StudentMangementSystem 
{
	
	static 	ArrayList<Student> students=new ArrayList<Student>();
	static Scanner sc=new Scanner(System.in);
	
	
	public static void main(String args[])
	{
		int choice;
		do {
			System.out.println("\n[==========Student Mangement Syastem============]");
			System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            
            switch (choice) {
            case 1: addStudent(); break;
            case 2: viewStudents(); break;
            case 3: updateStudent(); break;
            case 4: deleteStudent(); break;
            case 5: System.out.println("Exiting... Thank you!"); break;
            default: System.out.println("Invalid choice!");
        }
    } while (choice != 5);
}
	
	 // Create
    static void addStudent() {
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt(); sc.nextLine();
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Age: ");
        int age = sc.nextInt(); sc.nextLine();
        System.out.print("Enter Course: ");
        String course = sc.nextLine();

        students.add(new Student(id, name, age, course));
        System.out.println("Student added successfully!");
			
		}
    
    // Read
    static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No students available.");
        } else {
            System.out.println("\n[--- List of Students ---]");
            for (Student s : students) {
                System.out.println(s);
            }
        }
    }
    
    
    // Update
    static void updateStudent() {
        System.out.print("Enter Student ID to update: ");
        int id = sc.nextInt(); sc.nextLine();

        for (Student s : students) {
            if (s.getId() == id) {
                System.out.print("Enter new name: ");
                String name = sc.nextLine();
                System.out.print("Enter new age: ");
                int age = sc.nextInt(); sc.nextLine();
                System.out.print("Enter new course: ");
                String course = sc.nextLine();

                s.setName(name);
                s.setAge(age);
                s.setCourse(course);

                System.out.println("Student updated successfully!");
                return;
            }
        }
        System.out.println("Student not found!");
    }
    
    
    // Delete
    static void deleteStudent()
    {
        System.out.print("Enter Student ID to delete: ");
        int id = sc.nextInt(); sc.nextLine();

        Student toRemove = null;
        for (Student s : students) 
        {
        	 if (s.getId() == id) 
        	 {
                 toRemove = s;
                 break;
             }
         }
         if (toRemove != null) 
         {
             students.remove(toRemove);
             System.out.println("Student deleted successfully!");
         } 
         else
         {
             System.out.println("Student not found!");
         }
     }
 


    
    
	}
	
	
	


