package org.example.dao;

import java.util.List;

public interface IDAO<T> {
    boolean create(T obj);
    List<T> read();
    T findById(int id);
    boolean update(T obj);
    boolean delete(int id);
}
