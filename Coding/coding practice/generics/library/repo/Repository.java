package generics.library.repo;

import generics.library.items.Item;

import java.util.List;
import java.util.Optional;

public interface Repository<T extends Item> {
    void save(T item);
    Optional<T> findById(String id);
    List<T> findAll();
}
