public class ThreadsAndLambda{
    public static void main(String args[]){
        Runnable r1 = new Runnable() {
            public void run(){
                for(int i = 0; i<100; i++){
                    System.out.println("Hi");
                    try{
                        Thread.sleep(10);
                    }catch(Exception e){
                        System.out.println(e);
                    }
                }
            }
        };
        Runnable r2 = () -> {
            for(int i = 0; i<100; i++){
                System.out.println("Hello");
                try{
                    Thread.sleep(10);
                }catch(Exception e){
                    System.out.println(e);
                }
            }
        };
        Thread t1 = new Thread(r1);
        Thread t2 = new Thread(r2);
        t1.start();
        t2.start();
        //The above method (t1 and r1) is normal method for anonymous class which implements runnalble
        //but if you want to implement Lambda in it watch t2 and r2
    }
}