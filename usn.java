import java.util.Scanner;

class Student
{
    String usn;
    String name;
    String branch;
    String phoneNumber;

    // Method to read student details
    void readDetails(Scanner scanner)
    {
        System.out.print("Enter USN: ");
        usn = scanner.next();

        System.out.print("Enter Name: ");
        name = scanner.next();

        System.out.print("Enter Branch: ");
        branch = scanner.next();

        System.out.print("Enter Phone Number: ");
        phoneNumber = scanner.next();
    }

    // Method to print student details in a single row
    void displayDetails()
    {
        System.out.printf("%-15s %-15s %-10s %-15s\n",
                usn, name, branch, phoneNumber);
    }
}

public class StudentDetails
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of students (N): ");
        int n = scanner.nextInt();

        // Create an array of Student objects
        Student[] students = new Student[n];

        // Read details for N students
        for (int i = 0; i < n; i++)
        {
            System.out.println("\nEnter details for student " + (i + 1) + ":");

            students[i] = new Student();
            students[i].readDetails(scanner);
        }

        // Print the neat table
        System.out.println("\n--- Student Details List ---");

        System.out.printf("%-15s %-15s %-10s %-15s\n",
                "USN", "Name", "Branch", "Phone Number");

        System.out.println(" ");

        for (int i = 0; i < n; i++)
        {
            students[i].displayDetails();
        }

        scanner.close();
    }
}