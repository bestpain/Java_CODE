package generics.library.items;


public class Magazine extends Item {
    private final String publisher;

    public Magazine(String id, String title, String publisher) {
        super(id, title);
        this.publisher = publisher;
    }

    public String getPublisher() { return publisher; }

    @Override
    public String toString() {
        return super.toString().replace("}", ", publisher='" + publisher + "'}");
    }
}