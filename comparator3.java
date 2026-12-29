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

public class comparator3{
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
        Comparator<Task> com1 = (i, j) -> i.priority>j.priority? 1:-1;
        Collections.sort(list, com1);
        for(Task t : list){
            System.out.println(t.name + " : " + t.priority);
        }
        sc.close();
    }
}