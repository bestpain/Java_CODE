package generics.library.items;

public abstract class Item {
    private final String id;
    private final String title;

    protected Item(String id, String title) {
        this.id = id;
        this.title = title;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{id='" + id + "', title='" + title + "'}";
    }
}
