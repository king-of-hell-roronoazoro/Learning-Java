/* Write a small Java program using ArrayList<String> that:
Adds at least 4 device or task names using .add(...).
Removes one item by value or index and updates another item using .set(...).
Prints the list size with .size() and loops through the remaining elements with a standard loop or for-each loop (for (String item : list)).*/
import java.util.*;

public class ArrayList1{
    public static void main(String args[]){
        List<String> Array = new ArrayList<String>(); //dont use collection coz some of the methods are not there in collection adn we are using them here.
        System.out.println("Enter four names: ");
        Scanner sc = new Scanner(System.in);
        Array.add(sc.nextLine());
        Array.add(sc.nextLine());
        Array.add(sc.nextLine());
        Array.add(sc.nextLine());
        System.out.println("Which obj do you want to remove? (Enter index): ");
        Array.remove(sc.nextInt());
        sc.nextLine();
        System.out.println("What do you want to set it as instead? ");
        int fuckJava = sc.nextInt();
        sc.nextLine();
        Array.set(fuckJava, sc.nextLine());
        System.out.println("The size of the ArrayList is: " + Array.size());
        for(String name : Array){
            System.out.println(name);
        }
        System.out.println(Array);
        sc.close();
    }
}