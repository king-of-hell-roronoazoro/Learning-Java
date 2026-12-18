/*Challenge: Basic Inheritance (Animal -> Dog)

Create a parent class Animal and a child class Dog that extends Animal:

Challenge: Basic extends
Create a class Animal with a method void eat() that prints "Eating...".
Create a class Dog extends Animal with a method void bark() that prints "Barking...".
In main, make a Dog object and call both eat() and bark(). */

import java.util.*;

class Animal{
    void eat(){
        System.out.println("Eating...");
    }
}

class Dog extends Animal{
    void bark(){
        System.out.println("Barking...");
    }
}

public class Inheritance1{
    public static void main(String a[]){
        Dog fluffy = new Dog();
        fluffy.eat();
        fluffy.bark();
    }
}