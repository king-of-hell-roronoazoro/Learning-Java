class Laptop{
    void code(Laptop lap){
        System.out.println("Coding...");
    }
}

class Desktop{
    void code(){
        System.out.println("coding but faster ig...");
    }
}

public class passingClasses{
    public static void main(String args[]){
        Laptop L1 = new Laptop();
        L1.code(L1);
        Desktop D1 = new Desktop();
        D1.code();
    }
}