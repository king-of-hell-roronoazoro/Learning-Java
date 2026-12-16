//Use a static block to initialize a static int[] defaultMarks array of size 3 (with values like {80, 85, 90}) once when the class loads,
// then print them in main.

import java.util.*;

public class static_keyword3{
    static int[] defaultMarks; //if you declare it inside static block it will become local to it cant be accesses in main
    static{//static block
        defaultMarks = new int[]{1, 2, 3}; //shorthand {1, 2, 3} only works at the exact moment you declare a new variable
                                             //so if when u declare it seperatly you have to use new int[]
    }
    public static void main(String aswd[]){
        for(int i = 0; i<3; i++){
            System.out.println(defaultMarks[i]);
        }
    }
}