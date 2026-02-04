package unitFive;

public class Book {
    // Fields (attributes)
    public String title;
    public String author;
    public int pages;

    // Public member method
    public void printSummary() {
        System.out.println(title + " by " + author + " (" + pages + " pages)");
    }
}
