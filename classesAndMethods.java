import java.util.*;

class student {
    String name;
    int marks[];
    int rollno;

    void take_input(int n, Scanner sc) {
        sc.nextLine(); // consume leftover newline
        System.out.println("Enter the name of the student " + n + ": ");
        name = sc.nextLine();

        marks = new int[6];
        System.out.println("Enter the marks of the student " + n + ": ");
        for (int i = 0; i < 6; i++) {
            marks[i] = sc.nextInt();
        }

        System.out.println("Enter the roll number of the student " + n + ": ");
        rollno = sc.nextInt();
    }
    void print_output(){
        System.out.println("Student name: " + name);
        System.out.println("Roll number: " + rollno);
        float avg_mks, sum = 0;
        for(int i = 0; i<6; i++){
            sum += marks[i];
        }
        avg_mks = sum/6;
        System.out.println("Avarage marks: " + avg_mks);
    }
}

public class classesAndMethods {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of students: ");
        int numberOfStudents = sc.nextInt();

        student students[] = new student[numberOfStudents];
        for (int i = 0; i < numberOfStudents; i++) {
            students[i] = new student();
            students[i].take_input(i + 1, sc);
        }

        for (int i = 0; i < numberOfStudents; i++) {
            students[i].print_output();
        }

        sc.close();
    }
}