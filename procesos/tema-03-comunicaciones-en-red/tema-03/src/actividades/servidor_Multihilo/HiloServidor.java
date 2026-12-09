package actividades.servidor_Multihilo;
import java.io.*;
import java.net.Socket;

public class HiloServidor extends Thread {
    private final Socket cliente;
    private final RegistroEmpleados registro;

    public HiloServidor(Socket cliente, RegistroEmpleados registro) {
        this.cliente = cliente;
        this.registro = registro;
    }

    @Override
    public void run() {

        try (Socket socket = cliente;
             ObjectInputStream entrada = new ObjectInputStream(
                     socket.getInputStream());
             DataOutputStream salida = new DataOutputStream(
                     socket.getOutputStream())) {

            // Recibir el objeto
            Empleado empleado = (Empleado) entrada.readObject();

            // Mostrar los datos en el servidor
            System.out.println("\n--- EMPLEADO RECIBIDO ---");
            System.out.println(empleado);
            System.out.println("------------------------");

            // Registrar empleado de forma sincronizada
            String respuesta = registro.agregarEmpleado(empleado);

            // Enviar respuesta al cliente
            salida.writeUTF(respuesta);
            salida.flush();

            System.out.println(respuesta);

        } catch (EOFException e) {
            System.err.println("El cliente se desconectó inesperadamente.");

        } catch (ClassNotFoundException e) {
            System.err.println("Error al recibir el objeto: "
                    + e.getMessage());

        } catch (IOException e) {
            System.err.println("Error de comunicación con el cliente: "
                    + e.getMessage());
        }
    }
}

