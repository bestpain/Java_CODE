package generics.pb2.entity.Shelf;

import generics.pb2.LibraryItem;
import generics.pb2.entity.Item.Item;

import java.util.List;

public class Shelf<T extends Item> {
    private List<LibraryItem<T>> libraryItems;
}
