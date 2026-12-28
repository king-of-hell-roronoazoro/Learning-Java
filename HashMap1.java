/*Practice Question: Device / Task Counts with HashMap

Write a small Java program using Map<String, Integer> (such as HashMap) that:

Stores at least 4 device or task names as keys (String) and counts or priority numbers as values (Integer) using .put(...).
Updates one existing entry using .put(...) or .replace(...), and checks whether a key exists using .containsKey(...).
Prints the map size with .size() and loops through the entries using .entrySet() (for (Map.Entry<String, Integer> entry : map.entrySet())). */

import java.util.*;

public class HashMap1{
    public static void main(String args[]){
        Map <String,Integer> PriorityList = new <String,Integer> HashMap();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the task and the priority: ");
        PriorityList.put(sc.nextLine(), sc.nextInt());
        sc.nextLine();
        PriorityList.put(sc.nextLine(), sc.nextInt());
        sc.nextLine();
        PriorityList.put(sc.nextLine(), sc.nextInt());
        sc.nextLine();
        PriorityList.put(sc.nextLine(), sc.nextInt());
        sc.nextLine();
        System.out.println("update the priority, Enter the name of the task to proceed: ");
        String idk = sc.nextLine();
        if(PriorityList.containsKey(idk)){
            System.out.println("The entered task exists replacing it now");
            PriorityList.replace(idk, sc.nextInt());
        }else
            System.out.println("The task doesnt exist");
        System.out.println(PriorityList.size());
        for(String name : PriorityList.keySet()){
            System.out.println(name);
        }
        for(int i : PriorityList.values()){
                System.out.println(i);
        }
        sc.close();
    }
}