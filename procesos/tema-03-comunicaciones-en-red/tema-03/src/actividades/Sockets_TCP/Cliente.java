package actividades.Sockets_TCP;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.Scanner;

public class Cliente {
    public static void main(String[] args) {
        String host = "localhost";
        int puerto = 6000;

        try (Socket cliente = new Socket(host, puerto);
             DataInputStream entrada = new DataInputStream(cliente.getInputStream());
             DataOutputStream salida = new DataOutputStream(cliente.getOutputStream());
             Scanner sc = new Scanner(System.in)) {

            System.out.println("Conectado al servidor.");

            String cadena;

            do {
                System.out.print("Introduce una cadena (* para salir): ");
                cadena = sc.nextLine();

                salida.writeUTF(cadena);

                if (!cadena.equals("*")) {
                    int longitud = entrada.readInt();
                    System.out.println("Número de caracteres: " + longitud);
                }

            } while (!cadena.equals("*"));

            System.out.println("Cliente finalizado.");

        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}