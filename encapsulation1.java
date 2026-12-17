/*Exercise: Thermostat Class

Create a Thermostat class that represents a smart thermostat with a safe temperature range.

Private fields:
private double temperatureCelsius;
private String roomName;
Constructor:
Thermostat(String roomName, double initialTemp) — sets roomName and uses setTemperatureCelsius(initialTemp) so initial values also go through your validation rule.
Getter:
public double getTemperatureCelsius() — returns the current temperature so other code can read it and use the number (for example, converting to Fahrenheit or checking if it's above a threshold).
Validated setter:
public void setTemperatureCelsius(double newTemp) — only allow temperatures between 10.0 and 35.0 degrees Celsius (newTemp >= 10.0 && newTemp <= 35.0). If someone passes a value outside that range, print a warning message and leave temperatureCelsius unchanged.
Test in main:
Create a Thermostat object, try setting a valid temperature (like 22.5), try setting an invalid one (like -5.0 or 50.0), and print the result using getTemperatureCelsius(). */

import java.util.*;

class Thermostat{
    private double temperatureCelsius;
    private String roomString;
    Scanner sc = new Scanner(System.in);
    Thermostat(){
        System.out.println("Enter the room name: ");
        setName(sc.nextLine());
        System.out.println("Enter the temperature you want to set: ");
        setTemperatureCelsius(sc.nextDouble());
    }
    void setName(String name){
        roomString = name;
    }
    void setTemperatureCelsius(double temp){
        if(temp<10 || temp >35){
            System.out.println("Invalid temp.");
            return;
        }
        temperatureCelsius = temp;
    }
    double getTemperatureCelsius(){
        return temperatureCelsius;
    }
    String getRoomName(){
        return roomString;
    }
}

public class encapsulation1{
    public static void main(String idk[]){
        Thermostat thermostat1 = new Thermostat();
        thermostat1.setTemperatureCelsius(10);
        thermostat1.setTemperatureCelsius(122.5);
        thermostat1.getRoomName();
        thermostat1.getTemperatureCelsius();
    }
}