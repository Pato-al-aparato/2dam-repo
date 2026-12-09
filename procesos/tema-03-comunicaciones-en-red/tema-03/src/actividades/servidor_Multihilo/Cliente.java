package actividades.servidor_Multihilo;
import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Cliente {
    public static void main(String[] args) {

        String host = "localhost";
        int puerto = 6000;

        try (Scanner sc = new Scanner(System.in)) {

            // Introducir los datos
            System.out.println("--- DATOS DEL EMPLEADO ---");

            System.out.print("DNI: ");
            String dni = sc.nextLine();

            System.out.print("Nombre: ");
            String nombre = sc.nextLine();

            System.out.print("Edad: ");
            int edad = Integer.parseInt(sc.nextLine());

            System.out.print("Departamento: ");
            String departamento = sc.nextLine();

            System.out.print("Salario: ");
            double salario = Double.parseDouble(
                    sc.nextLine().replace(',', '.'));

            // Crear objeto empleado
            Empleado empleado = new Empleado(
                    dni, nombre, edad, departamento, salario);

            // Conectar con el servidor
            try (Socket socket = new Socket(host, puerto);
                 ObjectOutputStream salida = new ObjectOutputStream(
                         socket.getOutputStream());
                 DataInputStream entrada = new DataInputStream(
                         socket.getInputStream())) {

                System.out.println("\nConectado al servidor.");

                // Enviar objeto
                salida.writeObject(empleado);
                salida.flush();

                System.out.println("Empleado enviado.");

                // Recibir respuesta
                String respuesta = entrada.readUTF();

                System.out.println("\nRespuesta del servidor:");
                System.out.println(respuesta);

            }

        } catch (ConnectException e) {
            System.err.println("ERROR: El servidor no está disponible.");

        } catch (NumberFormatException e) {
            System.err.println("ERROR: Edad o salario incorrectos.");

        } catch (EOFException | SocketException e) {
            System.err.println("ERROR: Se perdió la conexión con el servidor.");

        } catch (IOException e) {
            System.err.println("ERROR de comunicación: " + e.getMessage());
        }
    }
}

