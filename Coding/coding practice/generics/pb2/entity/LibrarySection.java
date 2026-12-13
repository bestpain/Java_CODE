package generics.pb2.entity;

import generics.pb2.entity.Shelf.Shelf;

import java.util.List;

public abstract class LibrarySection<T extends Shelf> {
    private List<T> shelfs;
}
