@FunctionalInterface
interface Ab{
    int add(int i, int j);
}

@FunctionalInterface
interface AB{
    int sub(int a, int b);
}

public class LambdaExpressions2{
    public static void main(String args[]){
        Ab obj = new Ab(){
            public int add(int i, int j){
                return i+j;
            }
        };
        System.out.println(obj.add(6,7));
        //OR
        Ab obj1 = (i, j) -> i+j;
        System.out.println(obj1.add(6,7));

        //PART 2

        AB obj2 = new AB(){
            public int sub(int a, int b){
                System.out.println("a minus b is: ");
                return a-b;
            }
        };
        System.out.println(obj2.sub(6, 7));
        //OR
        AB obj3 = (a, b) -> { //it wont work coz a is already existing in main(String a[]) so i changed it to args[]
            System.out.println("a minus b is: ");
            return a-b;
        };
        System.out.println(obj3.sub(6, 7));
    }
}