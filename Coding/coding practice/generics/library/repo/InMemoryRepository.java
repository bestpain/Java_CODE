package generics.library.repo;

import generics.library.items.Item;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryRepository<T extends Item> implements Repository<T> {
    private final Map<String, T> store = new ConcurrentHashMap<>();

    @Override public void save(T item) { store.put(item.getId(), item); }
    @Override public Optional<T> findById(String id) { return Optional.ofNullable(store.get(id)); }
    @Override public List<T> findAll() { return new ArrayList<>(store.values()); }
}