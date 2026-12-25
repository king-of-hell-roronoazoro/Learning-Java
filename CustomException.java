import java.util.Scanner;

class customException extends Exception{
    public customException(String s){
        super(s);
    }
}

public class CustomException{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n1 = 100;
        int n2 = sc.nextInt();
        sc.close();
        try{
            if(n2 == 0)
                throw new customException("No zeros pls");
            n1 = n1/n2;
        }
        catch(customException e){
            System.out.println(e);
        }
        catch(Exception e){
            System.out.println("Invalid number");
        }
    }
}