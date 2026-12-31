
public class Student {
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
