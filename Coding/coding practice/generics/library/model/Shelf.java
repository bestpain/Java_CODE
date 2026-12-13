package generics.library.model;


import generics.library.items.Item;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Shelf<T extends Item> {
    private final String code;
    private final List<LibraryItem<T>> slots = new ArrayList<>();

    public Shelf(String code) { this.code = code; }

    public void add(LibraryItem<T> li) { slots.add(li); }
    public List<LibraryItem<T>> items() { return Collections.unmodifiableList(slots); }
    public String getCode() { return code; }

    @Override public String toString() { return "Shelf{" + code + ", items=" + slots.size() + "}"; }
}
