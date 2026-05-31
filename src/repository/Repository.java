package repository;

import java.util.List;

public interface Repository<T, ID> {
    void add(T entity);
    boolean remove(ID id);
    T findById(ID id);
    List<T> findAll();
    boolean exists(ID id);
}
