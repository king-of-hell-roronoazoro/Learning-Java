import java.util.Scanner;

public class palindrome {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String: ");
        StringBuilder n = new StringBuilder(sc.nextLine());
        String reverse = "";
        for (int i = n.length() - 1; i >= 0; i--) {
            reverse += n.charAt(i);
        }
        System.out.println("The reverse is: " + reverse);
        sc.close();
    }
}