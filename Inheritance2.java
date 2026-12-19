/*Challenge: Multilevel Inheritance (LivingThing -> Animal -> Dog)

Keep it simple—just methods and extends:

LivingThing with a method void breathe() that prints "Breathing...".
Animal extends LivingThing with a method void eat() that prints "Eating...".
Dog extends Animal with a method void bark() that prints "Barking...".
In main, create a Dog object and call breathe(), eat(), and bark(). */

class LivingThing{ //grandparent class
    void breathe(){
        System.out.println("Breathing...");
    }
}
class Animal extends LivingThing{ //parent class
    void eat(){
        System.out.println("Eating...");
    }
}
class Dog extends Animal{  //child class
    void bark(){
        System.out.println("Barking...");
    }
}

public class Inheritance2{
    public static void main(String a[]){
        Dog fluff = new Dog();
        fluff.bark();
        fluff.breathe();
        fluff.eat();
    }
}