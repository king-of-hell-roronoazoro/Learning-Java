/*1. Create a student class with a static int count = 0; that increments every time a student object is created,
 and print the total count after making 3 students.*/

import java.util.*;

class student{
    static int count = 0;
    //constructor (has same name so whenever u call the class it also gets called) constructors dont have return types
    student(){
        count++;
    }
    static void printcount(){
        System.out.println(count);
    }
}

public class static_keyword{
    public static void main(String i_didnt_know_i_could_put_anything_here_lol[]){
        System.out.println("Works fine!");
        int random = 35;
        student students[] = new student[random];
        for(int i = 0; i<random; i++){
            students[i] = new student();
        }
        student.printcount();
    }
}