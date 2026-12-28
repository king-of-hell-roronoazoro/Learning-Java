/* Practice Question: Unique Devices / Tasks with Set

Write a small Java program using Set<String> (such as HashSet or LinkedHashSet) that:
Adds at least 5 device or task names using .add(...), including at least one duplicate name, and prints the return value of .add(...) 
for the duplicate to see what Set does.
Checks whether a specific item exists using .contains(...) and removes one item using .remove(...).
Prints the set size with .size() and loops through the elements with a for-each loop (for (String item : set)). */

import java.util.*;

public class HashSet1{
    public static void main(String args[]){
        Set <String> Array = new <String> HashSet();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Names (must include atleast one duplicate name): ");
        Array.add(sc.nextLine());
        Array.add(sc.nextLine());
        Array.add(sc.nextLine());
        Array.add(sc.nextLine());
        Array.add(sc.nextLine());
        System.out.println("Enter the name you waana remove: ");
        String idk = sc.nextLine();
        boolean yesorno = false;
        yesorno = Array.contains(idk);
        if(yesorno){
            System.out.println("it exists!");
            System.out.println("Removing it.");
            Array.remove(idk);
        }
        else
            System.out.println("it doesnt exist");
        System.out.println(Array.size());
        for(String name : Array){
            System.out.println(name);
        }
        System.out.println(Array);
        sc.close();
    }
}