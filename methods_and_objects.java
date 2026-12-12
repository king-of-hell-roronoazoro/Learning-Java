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
        Calculator calc = new Calculator();
        float n1, n2;
        System.out.println("Enter the two numbers: ");
        n1 = sc.nextFloat();
        n2 = sc.nextFloat();
        switch (func){
            case "add":
                float result = calc.add(n1, n2);
                System.out.print("The result is: ");
                System.out.println(result);
                break;
            case "sub":

                break;
            case "mul":

                break;
            case "div":

                break;
            case "rem":

                break;
            default:
                System.out.println("Error in running the program. Please try again");
                break;
        }
        sc.close();
    }
}

class Calculator{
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