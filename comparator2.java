/* Practice Question: Sort Tasks by Priority (1 = High, 2 = Medium, 3 = Low)

Write a Java program (TaskComparatorPractice.java) that collects a list of tasks from the user and sorts them by priority using 
Collections.sort and a Comparator.
Requirements
Create a Task class with two fields: int priority and String title.
Add a constructor Task(Scanner sc) that prompts for priority (an integer like 1, 2, or 3) and title (a String), handling any leftover 
newline from nextInt() properly.
In main, ask how many tasks the user wants to enter, store them in a List<Task>, and print the Unsorted list.
Write a Comparator<Task> using new Comparator<Task>() and public int compare(Task t1, Task t2) that sorts tasks by priority 
in ascending order (lower number = higher priority comes first, e.g., 1 before 2 before 3).
Sort the list with Collections.sort(tasks, byPriority) and print the Sorted list. */

import java.util.*;

class MissmatchException extends Exception{
    MissmatchException(String s){
        super(s);
    }
}

class Task{
    int priority;
    String name;

    Task(Scanner sc){
        try{
            System.out.println("Enter priority (1, 2, 3) where 1 is the highest: ");
            priority = sc.nextInt();
            sc.nextLine();
            if(priority>3 || priority<1){
                throw new MissmatchException("The priority must be between 1 and 3 no more no less try again pls.");
            }
        }catch(MissmatchException e){
            System.out.println(e);
            return;
        }catch(Exception e){
            System.out.println(e);
        }
        System.out.println("Enter task: ");
        name = sc.nextLine();
    }
}

public class comparator2{
    public static void main(String args[]){
        List<Task> list = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        System.out.println("How many tasks do you want? ");
        int size = sc.nextInt();
        sc.nextLine();
        for(int i = 0; i<size; i++){
            list.add(new Task(sc));
        }
        System.out.println("Unsorted");
        for(Task t : list){
            System.out.println(t.name + " : " + t.priority);
        }
        System.out.println("Sorted acc to the priority");
        Comparator<Task> com1 = new Comparator<Task>() {
            public int compare(Task i, Task j){
                if(i.priority>j.priority){
                    return 1;
                }else if(i.priority == j.priority){
                    return 0;
                }else{
                    return -1;
                }
            }
        };
        Collections.sort(list, com1);
        for(Task t : list){
            System.out.println(t.name + " : " + t.priority);
        }
        sc.close();
    }
}