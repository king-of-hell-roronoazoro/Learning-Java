class one implements Runnable{
    public void run(){
        for(int i = 0; i<100; i++){
            System.out.println("Hi");
        }
    }
}

class two implements Runnable{
    public void run(){
        for(int i = 0; i<100; i++){
            System.out.println("Hello");
        }
    }
}

public class Threads3{
    public static void main(String args[]){
        one n1 = new one();
        two n2 = new two();
        Thread t1 = new Thread(n1);
        Thread t2 = new Thread(n2);
        t1.start();
        t2.start();
    }
}