/* Challenge: Employee -> Manager with this(...) and super(...)
Employee class:
Fields: String name; and double salary;.
Constructor Employee(String name, double salary) — sets both fields and prints "Employee: " + name + ", $" + salary.
Constructor Employee(String name) — uses this(name, 30000.0); to set a default salary.
Manager class (extends Employee):
Field: String department;.
Constructor Manager(String name, double salary, String department) — calls super(name, salary); and sets this.department = department;, printing "Department: " + department.
Constructor Manager(String name, String department) — uses this(name, 50000.0, department); so managers default to a 50000.0 salary.
In main:
Create at least one Employee (using the 1-arg constructor) and one Manager (using the 2-arg constructor), and print or trace the constructor execution order. */

class Employee{
    String name;
    double salary;
    Employee(String name, double salary){
        this.name = name;
        this.salary = salary;
        System.out.println("Employee: " + name + ", $" + salary);
    }
    Employee(String name){
        this(name, 30000.0);
    }
}

class Manager extends Employee{
    String department;
    Manager(String name, double salary, String department){
        super(name, salary);
        this.department = department;
        System.out.println("Department: " + department);
    }
    Manager(String name, String department){
        this(name, 50000.0 ,department);
    }
}

public class Inheritance5{
    public static void main(String args[]){
        Manager Accounts = new Manager("Karthikeya", "Accounts");
        Employee Ae1 = new Employee("Pranav");
    }
}