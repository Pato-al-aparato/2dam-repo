
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class GestorAlumnos {

    private final List<Alumno> alumnos = new ArrayList<>();

    public void agregarAlumno(Alumno alumno) {
        if (alumno == null || alumno.getNotas().isEmpty()) {
            throw new IllegalArgumentException(
                    "El alumno debe tener al menos una nota.");
        }

        alumnos.add(alumno);
    }

    public List<Alumno> obtenerAlumnos() {
        return new ArrayList<>(alumnos);
    }

    public List<Alumno> obtenerAprobados() {
        List<Alumno> aprobados = new ArrayList<>();

        for (Alumno alumno : alumnos) {
            if (alumno.estaAprobado()) {
                aprobados.add(alumno);
            }
        }

        return aprobados;
    }

    public List<Alumno> obtenerClasificacion() {
        List<Alumno> ordenados = new ArrayList<>(alumnos);

        ordenados.sort(
                Comparator.comparingDouble(Alumno::calcularMedia)
                        .reversed()
                        .thenComparing(Alumno::getNombreCompleto)
        );

        return ordenados;
    }
}
