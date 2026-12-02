package dao;

import modelo.Libro;

public interface LibroDAO {
    void insertar(Libro libro) throws DAOException;

    boolean actualizar(Libro libro) throws DAOException;

    boolean eliminar (String isbn) throws DAOException;

    Libro buscar(String isbn) throws DAOException;
}
