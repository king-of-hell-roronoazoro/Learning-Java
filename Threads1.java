/* Write a small Java program that creates one thread using a lambda (Runnable) to print "Running on a background thread" 
and starts it with .start(). */

class background extends Thread{
    public void run(){
        for(int i = 0; i<100; i++){
            System.out.println("Runnin in a thread");
        }
    }
}

class background1 extends Thread{
    public void run(){
        for(int i = 0; i<100; i++){
            System.out.println("Running in a thread");
        }
    }
}

public class Threads1{
    public static void main(String args[]){
        background obj1 = new background();
        background1 obj2 = new background1();
        obj1.start();
        obj2.start();
    }
}