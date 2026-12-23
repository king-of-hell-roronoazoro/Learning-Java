class ABC{
    public void print(){
        System.out.println("In A.print()");
    }
}

abstract class idk{
    public abstract void print1();
}

public class AnonymousInnerClass{
    public static void main(String arg[]){
        ABC obj1 = new ABC();
        obj1.print();
        ABC obj2 = new ABC(){
            public void print(){
                System.out.println("In the anonymous(nameless)) Inner(in AnonymousInnerClass) class");
            }
        };
        obj2.print();
        idk obj3 = new idk(){
            public void print1(){
                System.out.println("This is an anonymous abstract inner class! CRAZY shit");
            }
        };
        obj3.print1();
    }
}