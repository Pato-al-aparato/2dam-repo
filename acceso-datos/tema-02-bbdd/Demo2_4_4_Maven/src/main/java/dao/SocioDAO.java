package dao;

import modelo.Socio;

public interface SocioDAO {
    void insertar(Socio socio) throws DAOException;

    boolean actualizar(Socio socio) throws DAOException;

    boolean eliminar (String id) throws DAOException;

    Socio buscarPorId(String id) throws DAOException;
}