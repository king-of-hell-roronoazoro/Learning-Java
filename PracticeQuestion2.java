/* You're building a small command-line Dispatch Manager for a set of devices or tasks.
What the program needs to do:
Start with a menu or command loop using Scanner (and safely handle bad inputs like non-numbers with InputMismatchException / try-catch).
Maintain three collections:
A List (ArrayList) holding the ordered queue/log of jobs or device actions.
A Set (HashSet) tracking active or registered device/task names (no duplicates).
A Map (HashMap) mapping each name to a count, priority, or status code.
Define a custom checked exception (for example, DispatchException extends Exception) and throw it on an invalid state—such as trying to 
dispatch/update a name that isn't registered, or exceeding a max capacity/limit you pick—catching or declaring it with throws as fitting.
Run at least two worker threads (Runnable / Thread, .start(), .join()) that safely read or modify shared 
state inside synchronized blocks (for example, processing queued items or updating counts) without crashing or corrupting state.
At the end (or via a print option), display the state of your collections. */

import java.util.*;

class DispatchException extends Exception{
    DispatchException(String s){
        super(s);
    }
}

public class PracticeQuestion2{
    public static void main(String args[]){
        List<Integer> queue = new ArrayList<Integer>();
        Set<String> devices = new HashSet<String>();
        Map<String, Integer> status = new HashMap<>();
        Scanner sc = new Scanner(System.in);
        int run = 1;
        do{
            System.out.println("1. Add job  \n2. Run threads  \n3. Exit");
            int choice = 1;
            try{
                choice = sc.nextInt();
            }catch(InputMismatchException e){
                System.out.println(e);
                run = 0;
            }
            sc.nextLine();
            switch (choice) {
                case 1 -> { System.out.println("Enter the name of the posting and the number of jobs available: ");
                            String posting = sc.nextLine();
                            try{
                                int jobs = sc.nextInt();
                                sc.nextLine();
                                if(jobs<=0){
                                    throw new DispatchException("Invalid amount of jobs!");
                                }
                                devices.add(posting);
                                queue.add(jobs);
                                status.put(posting, jobs); 
                            }catch(DispatchException e){
                                System.out.println(e);
                            }catch(InputMismatchException e){
                                System.out.println(e);
                            }catch(Exception e){
                                System.out.println(e);
                            }
                }
                case 2 -> { Object obj = new Object();
                            Runnable run1 = () -> {
                                synchronized (obj){
                                    for(int i : queue){
                                        System.out.println(i);
                                    }
                                }
                            };
                            Runnable run2 = () ->{
                                synchronized (obj){
                                    for(String name : devices){
                                        System.out.println(name);
                                    }
                                }
                            };
                            Thread r1 = new Thread(run1);
                            Thread r2 = new Thread(run2);
                            r1.start();
                            r2.start();
                            try{
                                r1.join();
                                r2.join();
                            }catch(Exception e){
                                System.out.println(e);
                            }
                }
                case 3 -> run = 0;
                default -> System.out.println("Invalid option");
            }
        }while(run != 0);
        sc.close();
    }
}