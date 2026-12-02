package app;

import conexion.ConexionBD;
import dao.DAOException;
import dao.LibroDAO;
import dao.SocioDAO;
import dao.implementaciones.LibroDAOImplMySQL;
import dao.implementaciones.SocioDAOImplMySQL;
import modelo.Libro;
import modelo.Socio;

import java.nio.file.Path;

public class Principal {
    public static void main(String[] args) {
        Path ficheroPropiedades = args.length > 0 ? Path.of(args[0]) : Path.of("db.properties");

        try {
            // 1. Creamos objeto conexionBD
            ConexionBD conexionBD = new ConexionBD(ficheroPropiedades);

            // 2. Creamos objeto implementación de Libro
            LibroDAO libroDAO = new LibroDAOImplMySQL(conexionBD);
            SocioDAO socioDAO = new SocioDAOImplMySQL(conexionBD);

            Libro libro1 = new Libro("9780134685991", "Effective Java", 2018);
            Libro libro2 = new Libro("9780132350884", "Clean Code", 2008);
            Libro libroTemporal = new Libro("9780201633610", "Design Patterns", 1994);

            // 3. Insertar 2 libros
            insertar(libroDAO, libro1);
            insertar(libroDAO, libro2);

            // 4. Buscar un libro por ISBN
            buscar(libroDAO, libro1.getIsbn());

            // 5. Actualizar un libro que existe y otro que no existe
            actualizar(libroDAO, new Libro(libro1.getIsbn(), "Effective Java - actualizado", 2018));
            actualizar(libroDAO, new Libro("9780000000002", "Libro inexistente", 2024));

            // 6. Eliminar un libro
            eliminar(libroDAO, libro2.getIsbn());

            // 7. Insertar y eliminarlo otra vez
            insertar(libroDAO, libroTemporal);
            eliminar(libroDAO, libroTemporal.getIsbn());

            // 8. Buscar si existe el libro eliminado
            buscar(libroDAO, libroTemporal.getIsbn());


            // Prueba de la clase socio
            // 9. Insertar dos socios
            Socio socio1 = new Socio(12, "Marcos", "marcos123@gmail.com");
            Socio socio2 = new Socio(13, "Pepe", "pepe@gmail.com");

            // 10. Buscar socio por ID
            insertarSocio(socioDAO, socio1);
            insertarSocio(socioDAO, socio2);
            buscarSocio(socioDAO, socio1.getId());

            // 11. Actualizar socio ID
            actualizarSocio(socioDAO, new Socio(socio1.getId(), "Marcos actualizado", "marcos.actualizado@gmail.com"));

            // 12. Eliminar socio por ID
            eliminarSocio(socioDAO, socio2.getId());


        } catch (DAOException e) {
            System.err.println("No se pudo iniciar la demostración: " + e.getMessage());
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
}
