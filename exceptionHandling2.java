import java.util.*;

public class exceptionHandling2{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int n1 = 0;
        try{
            if(num == 0)
                throw new ArithmeticException("No zeros pls"); //creates exception
            n1 = 100/num;
        }
        catch(ArithmeticException e){ //accepts it
            System.out.println(e); //prints it
        }
        catch(Exception e){
            System.out.println(e);
        }
        System.out.println(n1);
    }
}