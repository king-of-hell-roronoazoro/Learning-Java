/* Practice Question: Sort Device Names by String Length
Write a Java program (ComparatorLengthPractice.java) that sorts a list of device/posting names by their string length using
a Comparator<String> passed to Collections.sort(list, comparator).
Requirements
Create an ArrayList<String> containing at least 5 device or posting names with varying lengths (include at least two strings with the same length).
Write a Comparator<String> using new Comparator<String>() and public int compare(String s1, String s2) that compares s1.length() 
and s2.length() in ascending order (shorter strings first).
Call Collections.sort(list, comparator) and print the sorted list.
(Optional extra) Write a second Comparator<String> that sorts by length in descending order (longer strings first) 
and call Collections.sort(list, descComparator). */

import java.util.*;

public class comparator{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        List <String> posting = new ArrayList<>();
        Comparator<String> com1 = new Comparator<String>() {
            public int compare(String s1, String s2){
                if(s1.length() == s2.length())
                    return 0;
                else if(s1.length()>s2.length())
                    return 1;
                else
                    return -1;
            }
        };
        System.out.println("Enter 5 postings: ");
        for(int i = 0; i<5; i++){
            posting.add(sc.nextLine());
        }
        Collections.sort(posting, com1);
        System.out.println(posting);
        sc.close();
    }
}