/* Grand Finale Capstone: Personal Study & Task Planner

Build a Java program (StudyPlannerFinale.java) that lets a user manage study tasks, validates input safely, 
sorts tasks in more than one way, and prints a filtered report using a Stream pipeline.

Topics & Features to Include
//Custom Class & Comparable (compareTo):
//Create a StudyTask class with String title, int priority (1 = High, 2 = Medium, 3 = Low), and int minutes (estimated study time).
//Implement Comparable<StudyTask> so the natural sort order puts lower priority numbers first (1 before 2 before 3), and breaks ties 
//by minutes ascending (shorter task first). Yeah sorry i misread it and sorted by string length instead
//Custom Exception & Safe Scanner Input:
//Create a custom exception (such as InvalidPriorityException extends Exception) when priority is outside 1–3.
//Read priority and minutes with Scanner, clear leftover newlines after nextInt(), and avoid returning early before reading title.
//Starter Data + User Input (List.of and ArrayList):
//Start with a small preset list using List.of(...) (for example, 2 preset tasks) and let the user add n more tasks into a mutable 
//List<StudyTask> (ArrayList).
//Multiple Sorting Ways (Comparable vs. Comparator):
//Sort once using natural order (Collections.sort(tasks) or tasks.sort(null)) and print using .forEach(...).
//Also define a custom Comparator<StudyTask> (using a lambda or Comparator.comparingInt(...))—for example, sorting by title alphabetically.
//Stream Pipeline (filter, distinct, map, sorted, forEach):
//Run a stream pipeline on tasks that:
//Keeps tasks with priority <= 2 (High or Medium) using .filter(...)
//Removes duplicate tasks using .distinct()
//Sorts using your custom Comparator or natural order with .sorted(...)
//Converts each StudyTask into a summary line (such as "[P1 | 30m] Revise Streams") using .map(...)
Prints each line with .forEach(...) */

import java.util.*;

class InvalidPriorityException extends Exception{
    InvalidPriorityException(String s){
        super(s);
    }
}

class StudyTask implements Comparable<StudyTask>{
    String title;
    int priority;
    int minutes;

    StudyTask(Scanner sc){
        System.out.println("Enter the title of the task: ");
        this.title = sc.nextLine();
        try{
            System.out.println("Enter the priority: ");
            this.priority = sc.nextInt();
            sc.nextLine();
            if(this.priority<=0 || this.priority>3){
                throw new InvalidPriorityException("Priority must be between 1 and 3!");
            }
        }catch(InvalidPriorityException e){
            System.out.println(e);
        }catch(Exception e){
            System.out.println(e);
        }
        try{
            System.out.println("Enter the time needed: ");
            this.minutes = sc.nextInt();
            sc.nextLine();
            if(minutes<=0){
                throw new Exception("The time must be >0 minutes!");
            }
        }catch(Exception e){
            System.out.println(e);
        }
    }

    //second constructor for the presetList

    StudyTask(String title, int priority, int minutes){
        this.priority = priority;
        this.minutes =  minutes;
        this.title = title;
    }
    
    // public int compareTo(StudyTask that){
    //     if(this.priority>that.priority){
    //         return 1;
    //     }else if (this.priority==that.priority){
    //         if(this.title.length()>that.title.length()){
    //             return 1;
    //         }else{
    //             return -1;
    //         }
    //     }else{
    //         return -1;
    //     }
    // }

    public int compareTo(StudyTask that) {
        if (this.priority > that.priority) {
            return 1;
        } else if (this.priority == that.priority) {
            if (this.title.length() > that.title.length()) {
                return 1;
            } else if (this.title.length() < that.title.length()) {
                return -1;
            } else {
                return 0;
            }
        } else {
            return -1;
        }
    }

}

public class StudyPlannerFinale{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        List<StudyTask> presetList = List.of(new StudyTask("Math", 1, 30), new StudyTask("History", 2, 45));
        List<StudyTask> taskList = new ArrayList<>(presetList); //adding both lists objs
        System.out.println("How many tasks do you want to add?");
        int size = sc.nextInt();
        sc.nextLine();
        for(int i = 0; i<size; i++){
            taskList.add(new StudyTask(sc));
        }
        System.out.println("Layout:\ntitle : priority : minutes");
        System.out.println("Unsorted stack");
        for(StudyTask s : taskList){
            System.out.println(s.title + " : " + s.priority + " : " + s.minutes);
        }
        System.out.println("-----------------------------------------------------------");
        System.out.println("Sorted stack");
        Collections.sort(taskList);
        for(StudyTask s : taskList){
            System.out.println(s.title + " : " + s.priority + " : " + s.minutes);
        }
        System.out.println("Sorted by comparator");
        // Comparator<StudyTask> com1 = new Comparator<StudyTask>() {
        //     public int compare(StudyTask s1, StudyTask s2){
        //         if(s1.priority>s2.priority){
        //             return 1;
        //         }else if(s1.priority == s2.priority){
        //             if(s1.title.length()>s2.title.length()){
        //                 return 1;
        //             }else if(s1.title.length()<s2.title.length()){
        //                 return -1;
        //             }else{
        //                 return 0;
        //             }
        //         }else{
        //             return -1;
        //         }
        //     }
        // };
        Comparator<StudyTask> com1 = (s1, s2) -> s1.priority > s2.priority ? 1 :
                                                s1.priority < s2.priority ? -1 :
                                                s1.title.length() > s2.title.length() ? 1 :
                                                s1.title.length() < s2.title.length() ? -1 : 0; //much simpler isnt it
        Collections.sort(taskList, com1);
        for(StudyTask s : taskList){
            System.out.println(s.title + " : " + s.priority + " : " + s.minutes);
        }
        System.out.println("Using forEach");
        taskList.forEach(tasks->System.out.println(tasks.title + " : " + tasks.priority + " : " + tasks.minutes)); //auto creates tasks obj of StudyTasks and loops through.
        // Comparator<StudyTask> com2 = (s1, s2) -> s1.title.charAt(0) > s2.title.charAt(0) ? 1 : s1.priority < s2.priority ? -1 : 0;
        Comparator<StudyTask> com2 = (s1, s2) -> s1.title.compareTo(s2.title); //to compare the first letter.
        System.out.println("-----------------------------------------------------");
        System.out.println("Streams");
        // Stream<Integer> pipeline = taskList.stream().filter(tasks->tasks.priority<=2).distinct().sorted(com1).map(tasks->tasks.title + " (" + tasks.minutes + " min)").forEach(task -> {
        //                                                                                                                                                                         if (task.priority == 1) {
        //                                                                                                                                                                             System.out.println("[HIGH] " + task.title + " - " + task.minutes + " min");
        //                                                                                                                                                                         } else {
        //                                                                                                                                                                             System.out.println("[NORMAL] " + task.title + " - " + task.minutes + " min");
        //                                                                                                                                                                         }
        //                                                                                                                                                                             });  
        taskList.stream()
            .filter(task -> task.priority <= 2)
            .distinct()
            .sorted(com1)
            .forEach(task -> {
                                if (task.priority == 1) {
                                    System.out.println("[HIGH] " + task.title + " - " + task.minutes + " min");
                                } else {
                                    System.out.println("[NORMAL] " + task.title + " - " + task.minutes + " min");
                                }
                            });

        //auto creates tasks obj so you can use .priority etc same like forEach.
        //sorts acc to com1's rules
        sc.close();
    }
}