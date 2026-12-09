package app;

import conexion.ConexionBD;
import dao.DAO;
import dao.DAOException;
import dao.LibroDAO;
import dao.SocioDAO;
import dao.implementaciones.LibroDAOImplMySQL;
import dao.implementaciones.SocioDAOImplMySQL;
import modelo.Libro;
import modelo.Socio;

import java.nio.file.Path;
import java.sql.SQLException;

public class Principal {
    public static void main(String[] args) {
        Path ficheroPropiedades = args.length > 0 ? Path.of(args[0]) : Path.of("db.properties");

        try {
//            // 1. Creamos objeto conexionBD
            ConexionBD conexionBD = new ConexionBD(ficheroPropiedades);
//
//            // 2. Creamos objeto implementación de Libro
            LibroDAO libroDAO = new LibroDAOImplMySQL(conexionBD);
//
//            // 3. Insertar 2 libros
//            libroDAO.insertar(new Libro("657867309", "El Quijote", 1605));
//            libroDAO.insertar(new Libro("657867847", "El señor de los anillos", 1955));
//
//            // 4. Buscar un libro por isbn (que exista)
//            System.out.println("¿Existe? " + libroDAO.buscar("657867309"));
//
//            // 5. Actualizar un libro que exista y otro que no exista
//            System.out.println("¿Actualizado? " + libroDAO.actualizar(
//                    new Libro("657867309", "El Quijote - actualizado", 1605)
//            ));
//
//            System.out.println("¿Actualizado? " + libroDAO.actualizar(
//                    new Libro("123456789", "Libro inexistente", 2024)
//            ));
//
//            // 6. Eliminar un libro
//            System.out.println("¿Eliminado? " + libroDAO.eliminar("657867847"));
//
//            // 7. Intentar eliminarlo otra vez
//            System.out.println("¿Eliminado? " + libroDAO.eliminar("657867847"));
//
//            // 8. Buscar si existe el libro eliminado
//            System.out.println("¿Existe? " + libroDAO.buscar("657867847"));


            // PRUEBA DE LA CLASE SOCIO
            SocioDAO socioDAO = new SocioDAOImplMySQL(conexionBD);

            // 9. Insertar dos socios
//            socioDAO.insertar(new Socio(12, "Marcos", "marcos@gmail.com"));
//            socioDAO.insertar(new Socio(13, "Pepe", "pepe@gmail.com"));
//
//            // 10. Buscar socio por ID
//            System.out.println("Encontrado: " + socioDAO.buscar(1));
//
//            // 11. Actualizar socio id
//            System.out.println("¿Actualizado? " + socioDAO.actualizar(
//                    new Socio(1, "Juan Pérez (actualizado)",
//                            "juan.perez.actualizado@example.com")));
//
//            // 12. Eliminar socio por id
//            System.out.println("¿Eliminado? " + socioDAO.eliminar(1));

            // Prueba genericos
            System.out.println("Prueba genericos");
            probar(libroDAO, new Libro("9780134685933","Los juegos del hambre", 1975),"9780134685991");
            probar(socioDAO, new Socio(100,"Ana","ejemplo@gmail.com"),12);


        } catch (DAOException e) {
            System.err.println("(Generado en Main). Error al acceder a la base de datos: " + e.getMessage());

            Throwable causa = e.getCause();

            if (causa instanceof SQLException) {
                SQLException sql = (SQLException) causa;

                System.err.println("  Motivo ...... " + sql.getMessage());
                System.err.println("  SQLState .... " + sql.getSQLState());
                System.err.println("  Código ...... " + sql.getErrorCode());
            }
        }
    }

    private static void insertar(LibroDAO libroDAO, Libro libro) {
        try {
            libroDAO.insertar(libro);
            System.out.println("Libro insertado: " + libro);
        } catch (DAOException e) {
            System.out.println("No se pudo insertar el libro " + libro.getIsbn() + ": " + e.getMessage());
        }
    }

    private static void buscar(LibroDAO libroDAO, String isbn) {
        try {
            Libro libro = libroDAO.buscar(isbn);
            System.out.println(libro == null
                    ? "No existe ningún libro con ISBN " + isbn
                    : "Libro encontrado: " + libro);
        } catch (DAOException e) {
            System.out.println("No se pudo buscar el libro " + isbn + ": " + e.getMessage());
        }
    }

    private static void actualizar(LibroDAO libroDAO, Libro libro) {
        try {
            boolean actualizado = libroDAO.actualizar(libro);
            System.out.println(actualizado
                    ? "Libro actualizado: " + libro
                    : "No existe ningún libro con ISBN " + libro.getIsbn() + " para actualizar");
        } catch (DAOException e) {
            System.out.println("No se pudo actualizar el libro " + libro.getIsbn() + ": " + e.getMessage());
        }
    }

    private static void eliminar(LibroDAO libroDAO, String isbn) {
        try {
            boolean eliminado = libroDAO.eliminar(isbn);
            System.out.println(eliminado
                    ? "Libro eliminado con ISBN " + isbn
                    : "No existe ningún libro con ISBN " + isbn + " para eliminar");
        } catch (DAOException e) {
            System.out.println("No se pudo eliminar el libro " + isbn + ": " + e.getMessage());
        }
    }

    private static void insertarSocio(SocioDAO socioDAO, Socio socio) {
        try {
            socioDAO.insertar(socio);
            System.out.println("Socio insertado: " + socio);
        } catch (DAOException e) {
            System.out.println("No se pudo insertar el socio " + socio.getId() + ": " + e.getMessage());
        }
    }

    private static void buscarSocio(SocioDAO socioDAO, int id) {
        try {
            Socio socio = socioDAO.buscar(id);
            System.out.println(socio == null
                    ? "No existe ningún socio con ID " + id
                    : "Socio encontrado: " + socio);
        } catch (DAOException e) {
            System.out.println("No se pudo buscar el socio " + id + ": " + e.getMessage());
        }
    }

    private static void actualizarSocio(SocioDAO socioDAO, Socio socio) {
        try {
            boolean actualizado = socioDAO.actualizar(socio);
            System.out.println(actualizado
                    ? "Socio actualizado: " + socio
                    : "No existe ningún socio con ID " + socio.getId() + " para actualizar");
        } catch (DAOException e) {
            System.out.println("No se pudo actualizar el socio " + socio.getId() + ": " + e.getMessage());
        }
    }

    private static void eliminarSocio(SocioDAO socioDAO, int id) {
        try {
            boolean eliminado = socioDAO.eliminar(id);
            System.out.println(eliminado
                    ? "Socio eliminado con ID " + id
                    : "No existe ningún socio con ID " + id + " para eliminar");
        } catch (DAOException e) {
            System.out.println("No se pudo eliminar el socio " + id + ": " + e.getMessage());
        }
    }

    private static <T, ID> void probar(DAO<T, ID> dao, T entidad, ID id) throws DAOException {
        dao.insertar(entidad);
        System.out.println("Buscar:  " + dao.buscar(id));
        System.out.println("Eliminar: " + dao.eliminar(id));
        System.out.println("Buscar tras eliminar: " + dao.buscar(id));
    }
}
