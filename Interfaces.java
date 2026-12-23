/*You're building a controller for a smart home system.

Different devices—like smart lights, thermostats, security cameras, and smart locks—can be added to the hub.
Some devices can be scheduled, some can be dimmed or adjusted, and some can send alerts or be locked/unlocked, 
while all of them belong to the smart home system and share common device traits like a name or power state.
Your program should store mixed devices in one place, trigger actions across them based on what they can do, 
and print a clean status report—deciding for yourself which parts belong in a base class, which parts belong in interfaces,
and which classes implement what. */

import java.util.*;

interface hub{
    void printSummary();
    void input(Scanner sc);
}

class smartLight implements hub{
    String condition;
    public void input(Scanner sc){
        System.out.println("Want to turn the light on or off?");
        condition = sc.nextLine();
        condition = condition.toLowerCase();
        setCondition(condition);
    }
    void setCondition(String condition){
        condition = condition.toLowerCase();
        if(condition.equals("off")){
            this.condition = "off";
        }
        else if(condition.equals("on")){
            this.condition = "on";
        }
        else{
            this.condition = "invalid";
            System.out.println("Invalid state");
        }
    }
    public void printSummary(){
        System.out.println("The current state of the light is: " + condition);
    }
}

class securityCam implements hub{
    String condition;
    boolean motion = false;
    public void input(Scanner sc){
        System.out.println("Want to turn the cam on or off?");
        condition = sc.nextLine();
        condition = condition.toLowerCase();
        if(condition.equals("off")){
            setCondition(condition, this.motion);
        }else if(condition.equals("on")){
            System.out.println("Any motion in the cam? enter true/false");
            motion = sc.nextBoolean();
            sc.nextLine();
            setCondition(condition, this.motion);
        }
    }
    void setCondition(String condition, boolean motion){
        condition = condition.toLowerCase();
        if(condition.equals("off")){
            this.condition = "off";
        }
        else if(condition.equals("on")){
            this.condition = "on";
        }
        else{
            this.condition = "invalid";
            System.out.println("Invalid state");
        }
        this.motion = motion;
    }
    public void printSummary(){
        System.out.println("The current state of the cam is: " + condition);
        if(motion == false){
            System.out.println("No motion detetced in the camera");
        }
        else
            System.out.println("The is some motion detected in the camera");
    }
}

class smartLock implements hub{
    String condition;
    public void input(Scanner sc){
        System.out.println("Want to lock or unlock the lock?");
        condition = sc.nextLine();
        condition = condition.toLowerCase();
        setCondition(condition);
    }
    void setCondition(String condition){
        condition = condition.toLowerCase();
        if(condition.equals("unlock")){
            this.condition = "unlock";
        }
        else if(condition.equals("lock")){
            this.condition = "lock";
        }
        else{
            this.condition = "invalid";
            System.out.println("Invalid state");
        }
    }
    public void printSummary(){
        System.out.println("The current state of the lock is: " + condition);
    }
}

public class Interfaces{
    class formatter{
        void print(){
            System.out.println("------------------------------------------------------");
        }
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        Interfaces i1 = new Interfaces();
        formatter f1 = i1.new formatter();
        smartLight L1 = new smartLight();
        L1.input(sc);
        L1.printSummary();
        L1.setCondition("Off");
        L1.printSummary();
        f1.print();
        securityCam cam1 = new securityCam();
        cam1.input(sc);
        cam1.printSummary();
        cam1.setCondition("On", true);
        cam1.printSummary();
        f1.print();
        smartLock lock1 = new smartLock();
        lock1.input(sc);
        lock1.printSummary();
        lock1.setCondition("lock");
        lock1.printSummary();
        sc.close();
    }
}