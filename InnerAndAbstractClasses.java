/* Problem: School Gradebook

You're building a small gradebook program for a teacher.

Students can have different types of assessments—for example, quizzes, lab assignments,
and final exams—and the teacher wants a single program that can store mixed assessments in one place,
calculate each one's weighted or final score, and print a clean summary report.
Some parts of how scores are calculated or displayed are shared across all assessments,
while other parts only make sense for specific assessment types or only belong inside the gradebook/assessment logic rather than being exposed everywhere. */

import java.util.Scanner;

abstract class assessments{
    Scanner sc = new Scanner(System.in);
    String name;
    String assessmentName;
    Double finalScore;
    double Score;
    double max = 10;
    boolean print = true;
    abstract void assessment();
    void PrintSummary(){
        if(print==true)
            System.out.println("The final score (in percentage) of the student " + name + " is: " + finalScore + "\nAssesment type: " + assessmentName);
    }
    void setMax(int max){
        this.max = max;
    }
}

class quiz extends assessments{
    void assessment(){
        System.out.println("Enter name: ");
        name = sc.nextLine();
        assessmentName = "Quiz";
        System.out.println("Enter Score: ");
        Score = sc.nextDouble();
        sc.nextLine();
        if(Score>max || Score<0){
            System.out.println("Invalid Score");
            print = false;
            return;
        }
        finalScore = (Score/max)*100;
    }
}

class labAssignment extends assessments{
    void assessment(){
        System.out.println("Enter name: ");
        name = sc.nextLine();
        assessmentName = "Lab Assignment";
        System.out.println("Enter Score: ");
        Score = sc.nextDouble();
        sc.nextLine();
        if(Score>max || Score<0){
            System.out.println("Invalid score");
            print = false;
            return;
        }
        finalScore = (Score/max)*100;
    }
}

public class InnerAndAbstractClasses{
    class formatter{
        void print(){
            System.out.println("-------------------------------------------------");
        }
    }
    public static void main(String args[]){
        InnerAndAbstractClasses n1 = new InnerAndAbstractClasses();
        formatter f1 = n1.new formatter();
        assessments Student1 = new quiz();
        Student1.assessment();
        Student1.PrintSummary();
        f1.print();
        assessments Student2 = new labAssignment();
        Student2.setMax(20);
        Student2.assessment();
        Student2.PrintSummary();
    }
}