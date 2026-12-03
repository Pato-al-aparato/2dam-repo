
import java.util.ArrayList;
import java.util.List;

public class Alumno {

    private final String nombre;
    private final String apellidos;
    private final List<Double> notas;

    public Alumno(String nombre, String apellidos) {
        if (nombre == null || nombre.isBlank()
                || apellidos == null || apellidos.isBlank()) {
            throw new IllegalArgumentException(
                    "El nombre y los apellidos son obligatorios.");
        }

        this.nombre = nombre.trim();
        this.apellidos = apellidos.trim();
        this.notas = new ArrayList<>();
    }

    public void agregarNota(double nota) {
        if (!Double.isFinite(nota) || nota < 0 || nota > 10) {
            throw new IllegalArgumentException(
                    "La nota debe estar entre 0 y 10.");
        }

        notas.add(nota);
    }

    public String getNombreCompleto() {
        return nombre + " " + apellidos;
    }

    public double calcularMedia() {
        if (notas.isEmpty()) {
            return 0;
        }

        double suma = 0;

        for (double nota : notas) {
            suma += nota;
        }

        return suma / notas.size();
    }

    public boolean estaAprobado() {
        return !notas.isEmpty() && calcularMedia() >= 5;
    }

    public List<Double> getNotas() {
        return new ArrayList<>(notas);
    }
}