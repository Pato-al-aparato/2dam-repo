package actividades.servidor_Multihilo;
import java.util.ArrayList;

public class RegistroEmpleados {
    private final ArrayList<Empleado> empleados = new ArrayList<>();

    public synchronized String agregarEmpleado(Empleado empleado) {
        if (empleado.getDni() == null ||
                empleado.getDni().isBlank()) {
            return "ERROR: DNI no válido. Total empleados: "
                    + empleados.size();
        }

        // Comprobar si el DNI ya existe
        for (Empleado e : empleados) {
            if (e.getDni().equals(empleado.getDni())) {
                return "ERROR: El empleado ya existe. Total empleados: "
                        + empleados.size();
            }
        }

        // Añadir empleado
        boolean agregado = empleados.add(empleado);

        if (agregado) {
            return "Empleado añadido correctamente. Total empleados: "
                    + empleados.size();
        } else {
            return "ERROR: No se pudo añadir. Total empleados: "
                    + empleados.size();
        }
    }
}

