package com.ucc.repository;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface IRepository<T> {
    List<T> listarTodos() throws SQLException;
    Optional<T> buscarPorId(int id) throws SQLException;
    T guardar(T entidad) throws SQLException;
    T actualizar(T entidad) throws SQLException;
    void eliminar(int id) throws SQLException;
}
