package actividades.Sockets_TCP;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Servidor {
    public static void main(String[] args) {
        int puerto = 6000;

        try (ServerSocket servidor = new ServerSocket(puerto)) {

            System.out.println("Servidor iniciado. Esperando cliente...");

            try (Socket cliente = servidor.accept();
                 DataInputStream entrada = new DataInputStream(cliente.getInputStream());
                 DataOutputStream salida = new DataOutputStream(cliente.getOutputStream())) {

                System.out.println("Cliente conectado.");

                String cadena;

                do {
                    cadena = entrada.readUTF();

                    if (!cadena.equals("*")) {
                        System.out.println("Cadena recibida: " + cadena);

                        int longitud = cadena.length();

                        salida.writeInt(longitud);
                    }

                } while (!cadena.equals("*"));

                System.out.println("Servidor finalizado.");
            }

        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}

