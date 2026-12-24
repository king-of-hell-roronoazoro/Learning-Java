/* Write a small Java method or program that reads a number with Scanner and divides 100 by it,
catching both non-integer input (InputMismatchException) and division by zero (ArithmeticException).
Bonus check: Clear any leftover bad token in Scanner if InputMismatchException triggers so the scanner isn't stuck on invalid input. */

import java.util.InputMismatchException;
import java.util.Scanner;

public class exceptionHandling1{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int n1 = 0;
        try{
            n1 = 100/num;
        }
        catch(InputMismatchException e){
            System.out.println("The number you inserted was not an integer");
        }
        catch(ArithmeticException e){
            System.out.println("The number cannot be zero");
        }
        catch(Exception e){
            System.out.println(e);
        }
        System.out.println(n1);
        sc.close();
    }
}