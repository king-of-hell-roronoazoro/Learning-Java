import java.util.*;
import java.util.function.Consumer;
public class ForEachMethod{
    public static void main(String args[]){
        List<Integer> list = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        System.out.println("How many?");
        int size = sc.nextInt();
        for(int i = 0; i<size; i++){
            list.add(sc.nextInt());
            sc.nextLine();
        }
        list.forEach(n->System.out.println(n));
        //OR
        /*Consumer<Integer> con = new Consumer<Integer>() {
            void accept(list n){
                System.out.println(n);
            }
        };*/
        list.forEach(con);
        Consumer<Integer> con1 = n -> System.out.println(n);
        list.forEach(con1);
        sc.close();
    }
}