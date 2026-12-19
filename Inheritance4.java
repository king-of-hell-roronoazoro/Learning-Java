class A{
    A(){
        System.out.println("In A");
    }
    A(int n){
        System.out.println("In A" + n);
    }
}
class B extends A{
    B(){
        //super(); its there by default
        System.out.println("In B");
    }
    B(int n){
        super(n); //calls parametrised constructor of A using n 
        System.out.println("In B" + n);
    }
}
public class Inheritance4{
    public static void main(String args[]){
        B b1 = new B();
        B b2 = new B(5);
    }
}