package actividades.servidor_Multihilo;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Servidor {
    public static void main(String[] args) {
        int puerto = 6000;

        RegistroEmpleados registro = new RegistroEmpleados();

        try (ServerSocket servidor = new ServerSocket(puerto)) {

            System.out.println("Servidor iniciado en puerto " + puerto);
            System.out.println("Esperando clientes...");

            while (true) {

                try {
                    // Aceptar un nuevo cliente
                    Socket cliente = servidor.accept();

                    System.out.println("Nuevo cliente conectado: "
                            + cliente.getInetAddress());

                    // Crear un hilo para el cliente
                    HiloServidor hilo = new HiloServidor(cliente, registro);

                    // Iniciar la ejecución del hilo
                    hilo.start();

                } catch (IOException e) {
                    System.err.println("Error al aceptar cliente: "
                            + e.getMessage());
                }
            }

        } catch (IOException e) {
            System.err.println("Error al iniciar el servidor: "
                    + e.getMessage());
        }
    }
}

