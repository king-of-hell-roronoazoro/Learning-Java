/*Challenge: Book Class with this

Create a Book class with private fields:

private String title;
private String author;
private int pages;

Build two constructors using this:

Book(String title, String author, int pages) — uses this.title = title;, this.author = author;, and this.pages = pages; (with pages > 0 validation; default to 1 if invalid).
Book(String title, String author) — uses this(title, author, 100); to delegate to the 3-argument constructor with a default page count of 100.

Add a method void printSummary() that prints "Title by Author (X pages)" using this where helpful.

In main, create one book with both arguments and one with all three arguments, then print both summaries. */

import java.util.*;

class Book{
    Scanner sc = new Scanner(System.in);
    private String title;
    private String author;
    private int pages;
    Book(){
        setTitle(sc.nextLine());
        setAuthor(sc.nextLine());
        setPages(sc.nextInt()); //nextInt() leaves a \n character so put it last or if you put it in middle put getChar() - C || sc.nextLine() after it.
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public String getAuthor() {
        return author;
    }
    public void setAuthor(String author) {
        this.author = author;
    }
    public int getPages() {
        return pages;
    }
    public void setPages(int pages) {
        if(pages<=0){
            pages = 1;
        }
        this.pages = pages;
    }
    void printSummary(){
        System.out.println(getTitle() + " by " + getAuthor() + " (" + getPages() + " pages)");
    }
}

public class thisKeyword{
    public static void main(String args[]){
        Book book1 = new Book();
        book1.printSummary();
    }
}