//Given a MathHelper class with static int square(int x) and int doubleIt(int x), write main to call both—and explain why calling doubleIt
//directly inside static void main fails without an object.

import java.util.*;

class MathHelper{
    static int square(int x){
        return x*x;
    }
    int doubleIt(int x){
        return 2*x;
    }
}

public class static_keyword2{
    public static void main(String ufrsukvbsuvbakfba[]){
        MathHelper m = new MathHelper();
        m.square(5);
        MathHelper.square(5); //this is better coz the method is static and has same memory location for all objs
        m.doubleIt(5);
    }
}