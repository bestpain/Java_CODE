package generics.library.model;

import generics.library.items.Digital;
import generics.library.items.Item;

public class DigitalLibraryItem<T extends Item & Digital> extends LibraryItem<T> {
    public DigitalLibraryItem(String libraryId, T item) { super(libraryId, item); }
    public String download() { return getItem().getDownloadLink(); }
}