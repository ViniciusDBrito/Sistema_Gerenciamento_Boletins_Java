package br.ifsp.infection.persistence;

import java.sql.SQLException;
import java.util.List;

public interface BulletinDao <T, K>{
    void insert(T element) throws SQLException;
    void delete(K id) throws SQLException;
    void update(T element) throws SQLException;
    boolean existsById(K id);
    List<T> findAll();
}
