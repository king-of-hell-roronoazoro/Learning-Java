/* Challenge: Dynamic Method Dispatch (Runtime Polymorphism)

Practice using a parent reference to hold different child objects and calling an overridden method.

Parent & children: Keep a base class (like Animal or Payment or Vehicle) with a method like process() or sound(), and create two subclasses that override it with different behavior.
Parent reference: In main, declare variables using the parent type (for example, Animal a;), assign a subclass object to it (a = new Dog();), call the method, then reassign a = new Cat(); and call the same method again.
Bonus twist: Put different subclass objects into a single parent-type array (for example, Animal[] group = { new Dog(), new Cat() };) and loop through calling the overridden method. */

class Animal {
    void sound() {
        System.out.println("....");
    }
}

class Dog extends Animal {
    void sound() {
        System.out.println("Bark");
    }
}

class Cat extends Animal {
    void sound() {
        System.out.println("Meow");
    }
}

public class Dynamic_Method_Dispatch {
    // This is an example of RUNTIME Polymorphism.
    public static void main(String args[]) {
        Animal Creature1 = new Animal();
        Creature1.sound();
        Creature1 = new Dog();
        Creature1.sound();
        Creature1 = new Cat();
        Creature1.sound();
        Animal[] group = { new Dog(), new Cat() };
        for (int i = 0; i < 2; i++) {
            group[i].sound();
        }
    }
}