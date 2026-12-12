import java.util.*;

/*class Calculator{
    float add(float n1, float n2){
        return n1+n2;
    }
    float sub(float n1, float n2){
        return n1-n2;
    }
    float mul(float n1, float n2){
        return n1*n2;
    }
    float div(float n1, float n2){
        return n1/n2;
    }
    float rem(float n1, float n2){
        return n1%n2;
    }
}*/

public class methods_and_objects{
    public static void main(String args[]){
        System.out.println("Welcome to the new and improved calculator");
        System.out.println("Enter which fucntion you want to use: ");
        Scanner sc = new Scanner(System.in);
        String func = sc.nextLine().trim().toLowerCase();
        calculator calc = new calculator();
        float n1, n2;
        System.out.println("Enter the two numbers: ");
        n1 = sc.nextFloat();
        n2 = sc.nextFloat();
        float result;
        switch (func){
            case "add":
                result = calc.add(n1, n2);
                System.out.print("The result is: ");
                System.out.println(result);
                break;
            case "sub":
                result = calc.sub(n1, n2);
                System.out.print("The result is: ");
                System.out.println(result);
                break;
            case "mul":
                result = calc.mul(n1, n2);
                System.out.print("The result is: ");
                System.out.println(result);
                break;
            case "div":
                if(n2 == 0){
                    System.out.println("The result is: INF");
                    break;
                }
                result = calc.div(n1, n2);
                System.out.print("The result is: ");
                System.out.println(result);
                break;
            case "rem":
                result = calc.rem(n1, n2);
                System.out.print("The result is: ");
                System.out.println(result);
                break;
            default:
                System.out.println("Error in running the program. Please try again");
                break;
        }
        sc.close();
    }
}

class calculator{
    float add(float n1, float n2){
        return n1+n2;
    }
    float sub(float n1, float n2){
        return n1-n2;
    }
    float mul(float n1, float n2){
        return n1*n2;
    }
    float div(float n1, float n2){
        return n1/n2;
    }
    float rem(float n1, float n2){
        return n1%n2;
    }
}