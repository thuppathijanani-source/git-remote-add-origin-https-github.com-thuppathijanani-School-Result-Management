import java.util.Scanner;

class Student {
    int rollNo;
    String name;
    int math, science, english;
    int total;
    double percentage;
    String grade;

    Student(int rollNo, String name, int math, int science, int english) {
        this.rollNo = rollNo;
        this.name = name;
        this.math = math;
        this.science = science;
        this.english = english;
        calculateResult();
    }

    void calculateResult() {
        total = math + science + english;
        percentage = total / 3.0;

        if (percentage >= 90)
            grade = "A+";
        else if (percentage >= 80)
            grade = "A";
        else if (percentage >= 70)
            grade = "B";
        else if (percentage >= 60)
            grade = "C";
        else if (percentage >= 50)
            grade = "D";
        else
            grade = "F";
    }

    void display() {
        System.out.println("----------------------------------");
        System.out.println("Roll No    : " + rollNo);
        System.out.println("Name       : " + name);
        System.out.println("Math       : " + math);
        System.out.println("Science    : " + science);
        System.out.println("English    : " + english);
        System.out.println("Total      : " + total);
        System.out.println("Percentage : " + percentage + "%");
        System.out.println("Grade      : " + grade);
        System.out.println("----------------------------------");
    }
}

public class SchoolResultManagement {

    static Scanner sc = new Scanner(System.in);
    static Student[] students = new Student[100];
    static int count = 0;

    static void addStudent() {
        System.out.print("Enter Roll No: ");
        int roll = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Math Marks: ");
        int math = sc.nextInt();

        System.out.print("Science Marks: ");
        int science = sc.nextInt();

        System.out.print("English Marks: ");
        int english = sc.nextInt();

        students[count++] = new Student(roll, name, math, science, english);

        System.out.println("\nResult Added Successfully!");
    }

    static void viewResults() {

        if (count == 0) {
            System.out.println("No Records Found.");
            return;
        }

        for (int i = 0; i < count; i++) {
            students[i].display();
        }
    }

    static void searchStudent() {

        System.out.print("Enter Roll No: ");
        int roll = sc.nextInt();

        boolean found = false;

        for (int i = 0; i < count; i++) {

            if (students[i].rollNo == roll) {
                students[i].display();
                found = true;
                break;
            }
        }

        if (!found)
            System.out.println("Student Not Found.");
    }

    static void deleteStudent() {

        System.out.print("Enter Roll No: ");
        int roll = sc.nextInt();

        boolean found = false;

        for (int i = 0; i < count; i++) {

            if (students[i].rollNo == roll) {

                for (int j = i; j < count - 1; j++) {
                    students[j] = students[j + 1];
                }

                students[count - 1] = null;
                count--;

                System.out.println("Record Deleted Successfully.");
                found = true;
                break;
            }
        }

        if (!found)
            System.out.println("Student Not Found.");
    }

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n==================================");
            System.out.println(" SCHOOL RESULT MANAGEMENT SYSTEM ");
            System.out.println("==================================");
            System.out.println("1. Add Student Result");
            System.out.println("2. View All Results");
            System.out.println("3. Search Result");
            System.out.println("4. Delete Result");
            System.out.println("5. Exit");
            System.out.print("Enter Choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    viewResults();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    deleteStudent();
                    break;

                case 5:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice.");
            }

        } while (choice != 5);

        sc.close();
    }
}