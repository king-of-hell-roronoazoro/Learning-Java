/* Quick Stream Practice: Even Numbers Squared & Sorted
Given a List<Integer> nums = List.of(7, 2, 9, 4, 2, 6);, write a one-line (or short) 
Java stream pipeline that:
Keeps only even numbers (filter)
Removes duplicates (distinct)
Squares each number (map)
Sorts them in ascending order (sorted)
Prints each result using .forEach(...) */

import java.util.*;
import java.util.stream.Stream;

public class Streams{
    public static void main(String args[]){
        List<Integer> nums = List.of(7,2,9,4,2,6);
        /*Stream<Integer> s1 = nums.stream();
        Stream<Integer> s2 = s1.filter(n->n%2==0);
        Stream<Integer> s3 = s2.distinct();
        Stream<Integer> s4 = s3.map(n->n*n);
        Stream<Integer> s5 = s4.sorted();*/
        //OR
        Stream<Integer> s1 = nums.stream().filter(n->n%2==0).distinct().map(n->n*n).sorted();
        s1.forEach(n->System.out.println(n));
    }
}