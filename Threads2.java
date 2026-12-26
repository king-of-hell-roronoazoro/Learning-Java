//Trying to print the hi and hello in a sequence using Thread.sleep();

class One extends Thread{
    public void run(){
        for(int i = 0; i<100; i++){
            System.out.println("hi");
            try{
                Thread.sleep(10);
            }catch(Exception e){
                System.out.println(e);
            }
        }
    }
}

class Two extends Thread{
    public void run(){
        for(int i = 0; i<100; i++){
            System.out.println("hello");
            try{
                Thread.sleep(10);
            }catch(Exception e){
                System.out.println(e);
            }
        }
    }
}

public class Threads2{
    public static void main(String args[]){
        One obj1 = new One();
        Two obj2 = new Two();
        obj1.start();
        try{
            Thread.sleep(5);
        }catch(Exception e){
            System.out.println(e);
        }
        obj2.start();
    }
}