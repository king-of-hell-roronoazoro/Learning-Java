/*Challenge: Vehicle -> Car & Bike (Method Overriding)

Build a class hierarchy where subclasses override a shared behavior from a parent class.

Base class (Vehicle): Include a field or method for the vehicle's name/type, and a method that calculates or returns a trip cost (for example, given a distance in kilometers, using a general base rate). Also include a method that prints a short trip summary.
Subclasses (Car and Bike): Both extend Vehicle, store their own per-kilometer rate (or relevant details), and override the trip cost method so Car and Bike calculate costs using their own rates.
In main: Create at least one Car and one Bike, compute trip costs for different distances, print their summaries, and verify each subclass runs its own overridden logic. */

class Vehicle{
    String name;
    String type;
    double base_price = 5.9;
    double cost = 0;
    Vehicle(String name, String type){
        this.name = name;
        this.type = type;
    }
    double cost(int kilometers){
        if(kilometers<=0){
            System.out.println("Invalid number of kilometers");
            return 0;
        }
        cost = kilometers*base_price;
        return kilometers*base_price; 
    }
    void summary(){
        System.out.println("Vehicle name: " + name + "\nType: " + type + "\nCost instilled: " + cost);
    }
}

class Bike extends Vehicle{
    double base_price = 3;
    Bike(String name, String type){
        super(name, type);
    }
    @Override
    double cost(int kilometers){
        cost = kilometers*this.base_price;
        return kilometers*this.base_price;
    }
}

class Car extends Vehicle{
    double base_price = 8.8;
    Car(String name, String type){
        super(name, type);
    }
    @Override
    //super.cost is exact opposite of this it calls the cost method of the parent class instead of the same class.
    double cost(int kilometers){
        cost = kilometers*this.base_price;
        return kilometers*this.base_price;
    }
}

public class methodOverRiding{
    public static void main(String args[]){
        Vehicle v1 = new Vehicle("G-Wagon", "SUV");
        System.out.println(v1.cost(100));
        v1.summary();
        Bike b1 = new Bike("Duke", "Bike");
        System.out.println(b1.cost(100));
        b1.summary();
        Car c1 = new Car("M5 CS", "Sedan");
        System.out.println(c1.cost(100));
        c1.summary();
    }
}