package generics.pb2.repository;

public interface Repository<T> {
    void save(T item);
    T findById(String id);
}
