/*Practice Question: Shared Ticket Counter with Validation & Coordination
Build a small program with a TicketCounter class and worker threads:
Shared state & synchronized: TicketCounter holds int ticketsAvailable (start at 5).
Write a synchronized method bookTicket(String user, int count) that:
Throws an IllegalArgumentException (declared with throws IllegalArgumentException) if count <= 0.
Throws a custom checked exception (e.g., SoldOutException) if count > ticketsAvailable.
Otherwise subtracts count from ticketsAvailable and prints a confirmation with the thread/user name and remaining tickets.
Worker threads (implements Runnable): Create worker tasks that attempt bookings 
(including a valid booking, an invalid 0 or negative count, and a request exceeding remaining tickets).
Catch exceptions inside run() so a single bad request does not crash the thread silently, and print clear error messages.
join() & finally in main:
Start the threads with .start().
Call .join() on each thread in main (handling InterruptedException) 
so main waits for all threads to finish before printing the final remaining ticket count.
Put a final status print (such as "Booking batch finished.") in a finally block in main. */

class SoldOutException extends Exception {
    SoldOutException(String message) {
        super(message);
    }
}

class TicketCounter {
    private int ticketsAvailable = 5;
    // synchronized ensures only one thread modifies ticketsAvailable at a time.
    // throws passes the exceptions up to the caller (run()) instead of catching them here.
    public synchronized void bookTicket(String user, int count)
            throws IllegalArgumentException, SoldOutException {
        if (count <= 0) {
            throw new IllegalArgumentException(user + ": count must be at least 1 (got " + count + ").");
        }
        if (count > ticketsAvailable) {
            throw new SoldOutException(user + ": requested " + count + ", only " + ticketsAvailable + " left.");
        }
        ticketsAvailable -= count;
        System.out.println("[" + Thread.currentThread().getName() + "] " + user + " booked " + count + " ticket(s). Remaining: " + ticketsAvailable);
    }
    public synchronized int getTicketsAvailable() {
        return ticketsAvailable;
    }
}

class BookingWorker implements Runnable {
    private final TicketCounter counter;
    private final String user;
    private final int count;

    BookingWorker(TicketCounter counter, String user, int count) {
        this.counter = counter;
        this.user = user;
        this.count = count;
    }
    @Override
    public void run() {
        try {
            counter.bookTicket(user, count);
        } catch (IllegalArgumentException | SoldOutException e) {
            System.out.println("[" + Thread.currentThread().getName() + "] Booking failed -> " + e.getMessage());
        }
    }
}

public class PracticeQuestion1 {
    public static void main(String[] args) {
        // ONE shared counter passed to every worker
        TicketCounter c = new TicketCounter();

        Thread t1 = new Thread(new BookingWorker(c, "Karthikeya", -1), "Worker-1");
        Thread t2 = new Thread(new BookingWorker(c, "Pranav", 3), "Worker-2");
        Thread t3 = new Thread(new BookingWorker(c, "Sanjay", 0), "Worker-3");
        Thread t4 = new Thread(new BookingWorker(c, "Vamsi", 4), "Worker-4");

        try {
            t1.start();
            t2.start();
            t3.start();
            t4.start();
            // Wait for every worker thread to finish before printing final count
            t1.join();
            t2.join();
            t3.join();
            t4.join();
            System.out.println("Final tickets remaining: " + c.getTicketsAvailable());
        }catch (InterruptedException e) {
            System.out.println("Main thread was interrupted: " + e.getMessage());
        }catch(Exception e){
            System.out.println(e);
        }finally {
            System.out.println("Booking batch finished.");
        }
    }
}
