package Library.Model;

public class Book{ //it won't work unless it's public
    private String author;
    protected String title;
    public Book(String author, String title){ //same here
        this.author = author;
        this.title = title;
    }
    public void PrintInfo(){ //same here
        System.out.println(author + " : " + title);
    }
}
