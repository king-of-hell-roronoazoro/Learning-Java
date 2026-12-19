class A{
    A(){
        System.out.println("Constructor of A");
    }
}
class B extends A{
    B(){
        System.out.println("Constructor of B");
    }
}
public class Inheritance3{
    public static void main(String args[]){
        B b1 = new B();
        //normall it should print the contructor of B why does it also print constructor of A??

        //ANSWER

        /*When you create a B object, Java has to set up the A part of it first so B can safely build on top of A.
        Even though you didn't write a call to A's constructor inside B(), Java automatically runs the parent class (A) no-argument constructor before running B's constructor body.
        Execution Order for new B()
        A() runs first: Sets up the parent (A) side of the object -> prints Constructor of A.
        B() runs second: Finishes setting up the child (B) side -> prints Constructor of B.
        Think of it like building a house: the foundation (A) gets poured before the second floor (B) gets finished. */
    }
}