/*Challenge: Rectangle with Overloaded Constructors

Create a Rectangle class with private fields:

private double width;
private double height;

Build three constructors with validation so width and height are always positive (> 0; default to 1.0 if zero or negative):

Rectangle(double width, double height) — sets both width and height (validating each).
Rectangle(double side) — creates a square where both width and height equal side (validating it).
Rectangle() — sets both width and height to 1.0.

Add a method double area() that returns width * height, and in main create one Rectangle using each of the three constructors and print each area. */

import java.util.*;

class Rectangle{
    private double width;
    private double height;

    Rectangle(){
        width = 1.0;
        height = 1.0;
    }
    Rectangle(double side){
        if(side<=0){
            side = 1;
        }
        width = side;
        height = width;
    }
    Rectangle(double width, double height){
        if(width<=0){
            width = 1;
        }
        if(height<=0){
            height = 1;
        }
        this.height = height;
        this.width = width;
    }
    double area(){
        return width*height;
    }
}

public class constructorOverloading{
    public static void main(String a[]){
        Rectangle r1 = new Rectangle();
        System.out.println(r1.area());
        Rectangle r2 = new Rectangle(10);
        System.out.println(r2.area());
        Rectangle r3 = new Rectangle(10, 1.3);
        System.out.println(r3.area());
    }
}