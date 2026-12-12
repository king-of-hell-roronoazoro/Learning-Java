//im hard coding the object properties since i dont have much time to spend on today

import java.util.*;

class student{
    String name;
    int marks[];
    int rollno;
}

public class arrays_and_objects_better {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        
        student s1 = new student();
        s1.name = "Sai";
        s1.rollno = 3;
        s1.marks = new int[3];
        s1.marks[0] = 99;
        s1.marks[1] = 98;
        s1.marks[2] = 96;
        
        student s2 = new student();
        s2.name = "Karthikeya";
        s2.rollno = 6;
        s2.marks = new int[3];
        s2.marks[0] = 9;
        s2.marks[1] = 19;
        s2.marks[2] = 23;
        
        student s3 = new student();
        s3.name = "Pranav";
        s3.rollno = 9;
        s3.marks = new int[3];
        s3.marks[0] = 67;
        s3.marks[1] = 69;
        s3.marks[2] = 42;

        //instead of doing all of that we could have used arrays.

        student students[] = new student[3];
        students[0] = s1;
        students[1] = s2;
        students[2] = s3;

        for(int i = 0; i<students.length; i++){
            System.out.print("Student roll number: " + students[i].rollno + ", Student name: " + students[i].name);
            for(int j = 0; j<students[i].marks.length; j++){
                System.out.print(", student marks: " + students[i].marks[j]);
            }
            System.out.println("\n");
        }

        sc.close();
    }
}
