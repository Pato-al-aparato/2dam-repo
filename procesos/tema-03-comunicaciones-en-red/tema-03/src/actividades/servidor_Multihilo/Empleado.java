package actividades.servidor_Multihilo;

import java.io.Serializable;

public class Empleado implements Serializable {

    private static final long serialVersionUID = 1L;

    private String dni;
    private String nombre;
    private int edad;
    private String departamento;
    private double salario;

    public Empleado() {
    }

    public Empleado(String dni, String nombre, int edad,
                    String departamento, double salario) {
        this.dni = dni;
        this.nombre = nombre;
        this.edad = edad;
        this.departamento = departamento;
        this.salario = salario;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    @Override
    public String toString() {
        return "DNI: " + dni +
                "\nNombre: " + nombre +
                "\nEdad: " + edad +
                "\nDepartamento: " + departamento +
                "\nSalario: " + salario;
    }
}
