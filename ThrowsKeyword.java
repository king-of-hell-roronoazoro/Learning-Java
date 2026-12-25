/*Write a small Java program with a helper method setBrightness(int level) that throws an IllegalArgumentException (with a clear message) 
if level is less than 0 or greater than 100.
Declare throws on the helper method: Mark setBrightness(int level) with throws IllegalArgumentException
(even though IllegalArgumentException is unchecked, declaring it explicitly shows the propagation path).
Do not catch inside setBrightness: Let the exception propagate to the caller.
Handle it in main: Call setBrightness(...) with both a valid value (like 75) and an out-of-range value (like 150),
catching IllegalArgumentException in main and printing the message. */

public class ThrowsKeyword{
    static void setBrightness(int level) throws IllegalArgumentException{
        if(level<0 || level>100){
            throw new IllegalArgumentException("Declare throws on the helper method: Mark setBrightness(int level) with throws IllegalArgumentException");
        }
    }
    public static void main(String args[]){
        try{
            setBrightness(0);
            setBrightness(101);
            setBrightness(-1);
        }
        catch(IllegalArgumentException e){
            System.out.println(e);
        }
    }
}