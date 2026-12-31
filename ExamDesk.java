import java.util.Scanner;

class Student {
    int rollNo;
    String name;
    int[] marks = new int[3];
    int total;
    double percentage;
    char grade;
    String result;

    void calculateResult() {
        total = 0;
        boolean pass = true;

        for (int i = 0; i < 3; i++) {
            total += marks[i];

            if (marks[i] < 35) {
                pass = false;
            }
        }

        percentage = total / 3.0;

        if (!pass) {
            result = "FAIL";
            grade = 'F';
        } else {
            result = "PASS";

            if (percentage >= 90)
                grade = 'A';
            else if (percentage >= 80)
                grade = 'B';
            else if (percentage >= 70)
                grade = 'C';
            else if (percentage >= 60)
                grade = 'D';
            else
                grade = 'E';
        }
    }

    void display() {
        System.out.println("\n----------------------------");
        System.out.println("Roll Number : " + rollNo);
        System.out.println("Name        : " + name);
        System.out.println("DSA Marks   : " + marks[0]);
        System.out.println("Maths Marks : " + marks[1]);
        System.out.println("Java Marks  : " + marks[2]);
        System.out.println("Total       : " + total + "/300");
        System.out.printf("Percentage  : %.2f%%\n", percentage);
        System.out.println("Grade       : " + grade);
        System.out.println("Result      : " + result);
        System.out.println("----------------------------");
    }
}

public class ExamDesk {

    static Student[] students = new Student[100];
    static int count = 0;

    static Scanner sc = new Scanner(System.in);

    // Add Student
    static void addStudent() {

        if (count == 100) {
            System.out.println("Student limit reached!");
            return;
        }

        Student s = new Student();

        System.out.print("Enter Roll Number: ");
        int roll = sc.nextInt();

        for (int i = 0; i < count; i++) {
            if (students[i].rollNo == roll) {
                System.out.println("Roll number already exists!");
                return;
            }
        }

        s.rollNo = roll;

        sc.nextLine();

        System.out.print("Enter Student Name: ");
        s.name = sc.nextLine();

        for (int i = 0; i < 3; i++) {
            do {
                System.out.print("Enter Subject " + (i + 1) + " Marks: ");
                s.marks[i] = sc.nextInt();

                if (s.marks[i] < 0 || s.marks[i] > 100) {
                    System.out.println("Enter marks between 0 and 100!");
                }

            } while (s.marks[i] < 0 || s.marks[i] > 100);
        }

        s.calculateResult();

        students[count] = s;
        count++;

        System.out.println("Student Added Successfully!");
    }

    // Display All Students
    static void displayResults() {

        if (count == 0) {
            System.out.println("No student records found!");
            return;
        }

        for (int i = 0; i < count; i++) {
            students[i].display();
        }
    }

    // Linear Search
    static void searchStudent() {

        System.out.print("Enter Roll Number to Search: ");
        int roll = sc.nextInt();

        boolean found = false;

        for (int i = 0; i < count; i++) {

            if (students[i].rollNo == roll) {
                System.out.println("Student Found!");
                students[i].display();
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student Not Found!");
        }
    }

    // Bubble Sort
    static void sortResults() {

        if (count == 0) {
            System.out.println("No records to sort!");
            return;
        }

        for (int i = 0; i < count - 1; i++) {

            for (int j = 0; j < count - i - 1; j++) {

                if (students[j].total < students[j + 1].total) {
                    Student temp = students[j];
                    students[j] = students[j + 1];
                    students[j + 1] = temp;
                }
            }
        }

        System.out.println("\nResults Sorted Successfully!");

        for (int i = 0; i < count; i++) {
            System.out.println("Rank " + (i + 1)
                    + " | " + students[i].name
                    + " | Total: " + students[i].total);
        }
    }

    // Display Topper
    static void displayTopper() {

        if (count == 0) {
            System.out.println("No student records found!");
            return;
        }

        int topper = 0;

        for (int i = 1; i < count; i++) {

            if (students[i].total > students[topper].total) {
                topper = i;
            }
        }

        System.out.println("\nTOPPER DETAILS");
        students[topper].display();
    }

    // Main Method
    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n================================");
            System.out.println(" EXAMDESK: RESULTS AND EVALUATION");
            System.out.println("================================");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Results");
            System.out.println("3. Search Student");
            System.out.println("4. Sort Results");
            System.out.println("5. Display Topper");
            System.out.println("6. Exit");

            System.out.print("Enter Your Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    displayResults();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    sortResults();
                    break;

                case 5:
                    displayTopper();
                    break;

                case 6:
                    System.out.println("Thank you for using ExamDesk!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}