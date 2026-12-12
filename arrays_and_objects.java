import java.util.*;

class student{
    String name;
    int marks;
    int rollno;
}

public class arrays_and_objects {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        
        student s1 = new student();
        s1.name = "Sai";
        s1.rollno = 3;
        s1.marks = 99;
        
        student s2 = new student();
        s2.name = "Karthikeya";
        s2.rollno = 6;
        s2.marks = 9;
        
        student s3 = new student();
        s3.name = "Pranav";
        s3.rollno = 9;
        s3.marks = 67;

        //instead of doing all of that we could have used arrays.

        student students[] = new student[3];
        students[0] = s1;
        students[1] = s2;
        students[2] = s3;

        for(int i = 0; i<students.length; i++){
            System.out.println("Student roll number: " + students[i].rollno + ", Student name: " + students[i].name + ", student marks: " + students[i].marks);
        }

        sc.close();
    }
}
