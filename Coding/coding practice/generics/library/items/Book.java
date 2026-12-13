package generics.library.items;

public class Book extends Item {
    private final String author;

    public Book(String id, String title, String author) {
        super(id, title);
        this.author = author;
    }

    public String getAuthor() { return author; }

    @Override
    public String toString() {
        return super.toString().replace("}", ", author='" + author + "'}");
    }
}