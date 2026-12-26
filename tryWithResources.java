/*Practice Question: Cleanup with finally and Try-With-Resources
Write a small Java program that reads a line of text using Scanner and parses it into an integer with Integer.parseInt(...).
Use try-with-resources: Declare Scanner sc = new Scanner(System.in) inside try (...) so Java closes it automatically at the end of the block.
Catch bad input: Catch NumberFormatException if the line isn't a valid integer and print a clear message.
Include a finally block: Print a cleanup/status message in finally so you can see it run whether parsing succeeds or fails. */

import java.util.Scanner;

public class tryWithResources{
    public static void main(String args[]){
        @SuppressWarnings("unused")
        int n;
        String s;
        try(Scanner sc = new Scanner(System.in)){
            s = sc.nextLine();
            n = Integer.parseInt(s);
        }catch(NumberFormatException e){
            System.out.println(e.getMessage());
            System.out.println("Not a valid integer");
        }
        finally{
            System.out.println("Check complete");
        }
    }
}