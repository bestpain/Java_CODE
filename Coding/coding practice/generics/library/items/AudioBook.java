package generics.library.items;


public class AudioBook extends Item implements Digital {
    private final String narrator;
    private final String link;

    public AudioBook(String id, String title, String narrator, String link) {
        super(id, title);
        this.narrator = narrator;
        this.link = link;
    }

    public String getNarrator() { return narrator; }

    @Override
    public String getDownloadLink() { return link; }

    @Override
    public String toString() {
        return super.toString().replace("}", ", narrator='" + narrator + "', link='" + link + "'}");
    }
}