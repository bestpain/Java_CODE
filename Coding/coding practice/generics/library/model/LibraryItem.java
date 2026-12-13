package generics.library.model;

import generics.library.items.Item;

public class LibraryItem<T extends Item> {
    private final String libraryId;
    private final T item;

    public LibraryItem(String libraryId, T item) {
        this.libraryId = libraryId;
        this.item = item;
    }

    public String getLibraryId() { return libraryId; }
    public T getItem() { return item; }

    @Override
    public String toString() {
        return "LibraryItem<" + item.getClass().getSimpleName() +
                ">{libraryId='" + libraryId + "', item=" + item + "}";
    }
}