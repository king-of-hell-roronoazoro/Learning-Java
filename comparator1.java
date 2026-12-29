import java.util.*;

class student{
    int age;
    String name;

    student(Scanner sc){
        System.out.println("Enter age: ");
        this.age = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter name: ");
        this.name = sc.nextLine();
    }

    void print(){
        System.out.println(name + " : " + age);
    }
}

public class comparator1{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        List <student> studs = new ArrayList<>();
        System.out.println("How many students do you want? ");
        int size = sc.nextInt();
        sc.nextLine();
        for(int i = 0; i<size; i++){
            studs.add(new student(sc));
        }
        System.out.println("Unsorted");
        for(student s : studs){
            System.out.println(s.name + " : " + s.age);
        }
        Comparator<student> com1 = new Comparator<student>() { //the syntax is new comp<>() not <>comp()
            public int compare(student i, student j){
                if(i.age>j.age){
                    return 1;
                }else if(i.age==j.age){
                    return 0;
                }else{
                    return -1;
                }
            }
        };
        Collections.sort(studs, com1);
        System.out.println("Sorted");
        for(student s : studs){
            System.out.println(s.name + " : " + s.age);
        }
    }
}