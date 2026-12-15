//enhanced loops

import java.util.*;

class student{
    String name;
    int marks[];
    int rollno;
}

public class enhanced_Loops{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //Q1
        int nums[] = {10, 20, 30, 40, 50};
        for(int n : nums){
            System.out.println(n);
        }
        //Q2
        int scores[] = {12, 7, 18, 25, 4, 9};
        int sum = 0;
        int even_Nos = 0;
        for(int n : scores){
            sum += n;
            if(n%2==0){
                even_Nos++;
            }
        }
        System.out.println(sum);
        System.out.println(even_Nos);
        //Q3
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

        student students[] = new student[3];
        students[0] = s1;
        students[1] = s2;
        students[2] = s3;
        for(student stud: students){
            System.out.println(stud.name);
            System.out.println(stud.rollno);
            System.out.println(stud.marks); //this wont work coz i need a second loop for this so dont bring this up. OK?
        }
        //Q4
        for(student stud: students){
            System.out.println(stud.name);
            System.out.println(stud.rollno);
            for(int n : stud.marks){
                System.out.println(n);
            }
        }
        //Q5
        int arr[] = {1, 2, 3};
        for (int x : arr) {
            x = x * 10; //this wont change the array it will only affect X.
        }
        sc.close();
    }
}