
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final GestorAlumnos gestor = new GestorAlumnos();

    private static boolean datosEjemploCargados = false;

    public static void main(String[] args) {

        try {
            int opcion;

            do {
                mostrarMenu();
                opcion = leerEntero("Selecciona una opcion: ", 0, 5);

                switch (opcion) {
                    case 1 -> registrarAlumno();
                    case 2 -> mostrarAlumnos();
                    case 3 -> mostrarAprobados();
                    case 4 -> mostrarClasificacion();
                    case 5 -> cargarDatosEjemplo();
                    case 0 -> System.out.println(
                            "Programa finalizado.");
                }

            } while (opcion != 0);

        } catch (NoSuchElementException e) {
            System.out.println(
                    "\nEntrada cerrada. Finalizando programa.");
        }
    }

    private static void mostrarMenu() {
        System.out.println("\n===== GESTION DE CALIFICACIONES =====");
        System.out.println("1. Registrar alumno");
        System.out.println("2. Mostrar alumnos y medias");
        System.out.println("3. Mostrar alumnos aprobados");
        System.out.println("4. Clasificacion por nota media");
        System.out.println("5. Cargar datos de ejemplo");
        System.out.println("0. Salir");
        System.out.println("====================================");
    }

    private static void registrarAlumno() {
        System.out.println("\n--- NUEVO ALUMNO ---");

        String nombre = leerTexto("Nombre: ");
        String apellidos = leerTexto("Apellidos: ");

        Alumno alumno = new Alumno(nombre, apellidos);

        int cantidad = leerEntero(
                "Numero de calificaciones (1-20): ", 1, 20);

        for (int i = 1; i <= cantidad; i++) {
            double nota = leerNota("Nota " + i + ": ");
            alumno.agregarNota(nota);
        }

        gestor.agregarAlumno(alumno);

        System.out.printf(
                "Alumno registrado. Media: %.2f%n",
                alumno.calcularMedia()
        );
    }

    private static void mostrarAlumnos() {
        System.out.println("\n--- LISTADO DE ALUMNOS ---");

        List<Alumno> alumnos = gestor.obtenerAlumnos();

        if (alumnos.isEmpty()) {
            System.out.println("No hay alumnos registrados.");
            return;
        }

        for (Alumno alumno : alumnos) {
            System.out.printf(
                    "%s | Notas: %s | Media: %.2f | %s%n",
                    alumno.getNombreCompleto(),
                    alumno.getNotas(),
                    alumno.calcularMedia(),
                    alumno.estaAprobado() ? "APROBADO" : "SUSPENSO"
            );
        }
    }

    private static void mostrarAprobados() {
        System.out.println("\n--- ALUMNOS APROBADOS ---");

        List<Alumno> aprobados = gestor.obtenerAprobados();

        int totalAprobados = aprobados.size();

        if (aprobados.isEmpty()) {
            System.out.println("No hay alumnos aprobados.");
            System.out.println(
                    "Total de alumnos aprobados: " + totalAprobados);
            return;
        }

        for (Alumno alumno : aprobados) {
            System.out.printf(
                    "%s | Media: %.2f%n",
                    alumno.getNombreCompleto(),
                    alumno.calcularMedia()
            );
        }

        System.out.println(
                "\nTotal de alumnos aprobados: " + totalAprobados);
    }

    private static void mostrarClasificacion() {
        System.out.println("\n--- CLASIFICACION ---");

        List<Alumno> alumnos = gestor.obtenerClasificacion();

        if (alumnos.isEmpty()) {
            System.out.println("No hay alumnos registrados.");
            return;
        }

        int posicion = 1;

        for (Alumno alumno : alumnos) {
            System.out.printf(
                    "%d. %s | Media: %.2f%n",
                    posicion++,
                    alumno.getNombreCompleto(),
                    alumno.calcularMedia()
            );
        }
    }

    private static String leerTexto(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String texto = scanner.nextLine().trim();

            if (!texto.isBlank()) {
                return texto;
            }

            System.out.println(
                    "Error: el campo no puede estar vacio.");
        }
    }

    private static int leerEntero(
            String mensaje, int minimo, int maximo) {

        while (true) {
            System.out.print(mensaje);
            String entrada = scanner.nextLine().trim();

            try {
                int numero = Integer.parseInt(entrada);

                if (numero >= minimo && numero <= maximo) {
                    return numero;
                }

                System.out.printf(
                        "Error: introduce un numero entre %d y %d.%n",
                        minimo, maximo
                );

            } catch (NumberFormatException e) {
                System.out.println(
                        "Error: introduce un numero entero valido.");
            }
        }
    }

    private static double leerNota(String mensaje) {
        while (true) {
            System.out.print(mensaje);

            String entrada = scanner.nextLine()
                    .trim()
                    .replace(',', '.');

            try {
                double nota = Double.parseDouble(entrada);

                if (Double.isFinite(nota)
                        && nota >= 0 && nota <= 10) {
                    return nota;
                }

                System.out.println(
                        "Error: la nota debe estar entre 0 y 10.");

            } catch (NumberFormatException e) {
                System.out.println(
                        "Error: introduce una nota numerica valida.");
            }
        }
    }

    private static void cargarDatosEjemplo() {

        if (datosEjemploCargados) {
            System.out.println(
                    "Los datos de ejemplo ya estan cargados.");
            return;
        }

        Alumno a1 = new Alumno("Lucia", "Garcia Lopez");
        a1.agregarNota(8);
        a1.agregarNota(9);
        a1.agregarNota(7);
        gestor.agregarAlumno(a1);

        Alumno a2 = new Alumno("Mario", "Fernandez Ruiz");
        a2.agregarNota(4);
        a2.agregarNota(3);
        a2.agregarNota(5);
        gestor.agregarAlumno(a2);

        Alumno a3 = new Alumno("Elena", "Sanchez Martin");
        a3.agregarNota(5);
        a3.agregarNota(5);
        gestor.agregarAlumno(a3);

        Alumno a4 = new Alumno("Daniel", "Torres Perez");
        a4.agregarNota(0);
        a4.agregarNota(10);
        gestor.agregarAlumno(a4);

        datosEjemploCargados = true;

        System.out.println(
                "Datos de ejemplo cargados correctamente.");
    }
}
