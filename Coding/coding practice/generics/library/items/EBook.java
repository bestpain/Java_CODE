package generics.library.items;

public class EBook extends Item implements Digital {
    private final String author;
    private final String link;

    public EBook(String id, String title, String author, String link) {
        super(id, title);
        this.author = author;
        this.link = link;
    }

    public String getAuthor() { return author; }

    @Override
    public String getDownloadLink() { return link; }

    @Override
    public String toString() {
        return super.toString().replace("}", ", author='" + author + "', link='" + link + "'}");
    }
}