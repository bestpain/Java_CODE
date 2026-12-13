package generics.library.model;

import generics.library.items.Item;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LibrarySection<T extends Item> {
    private final String name;
    private final List<Shelf<T>> shelves = new ArrayList<>();

    public LibrarySection(String name) { this.name = name; }
    public void addShelf(Shelf<T> shelf) { shelves.add(shelf); }
    public List<Shelf<T>> shelves() { return Collections.unmodifiableList(shelves); }

    @Override public String toString() { return "Section{" + name + ", shelves=" + shelves.size() + "}"; }
}