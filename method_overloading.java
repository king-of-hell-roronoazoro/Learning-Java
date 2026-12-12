import java.util.*;

public class method_overloading {

    public static int add(int n1, int n2) {
        return n1 + n2;
    }

    public static int add(int n1, int n2, int n3) {
        return n1 + n2 + n3;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter how many numbers you want to add: ");
        int nos = sc.nextInt();

        if (nos != 2 && nos != 3) {
            System.out.println("Not Valid Input.");
            sc.close();
            return;
        }

        int n1 = 0, n2 = 0, n3 = 0;
        int result = 0;
        System.out.println("Enter the numbers you want to add: ");

        if (nos == 2) {
            n1 = sc.nextInt();
            n2 = sc.nextInt();
            result = add(n1, n2);
        } else {
            n1 = sc.nextInt();
            n2 = sc.nextInt();
            n3 = sc.nextInt();
            result = add(n1, n2, n3);
        }

        System.out.println("The sum is: " + result);
        sc.close();
    }
}
