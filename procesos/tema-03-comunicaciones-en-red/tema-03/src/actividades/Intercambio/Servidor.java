package actividades.Intercambio;
import java.io.*;
import java.net.*;

public class Servidor {
    public static void main(String[] args) {
        int puerto = 6000;

        try (ServerSocket servidor = new ServerSocket(puerto)) {
            System.out.println("Servidor iniciado. Esperando cliente...");

            try (Socket cliente = servidor.accept()) {

                System.out.println("Cliente conectado.");

                ObjectOutputStream salida = new ObjectOutputStream(cliente.getOutputStream());
                ObjectInputStream entrada = new ObjectInputStream(cliente.getInputStream());

                while (true) {
                    Numeros numeros = (Numeros) entrada.readObject();

                    int numero = numeros.getNumero();

                    if (numero <= 0) {
                        System.out.println("Fin de la comunicación.");
                        break;
                    }

                    numeros.setCuadrado((long) numero * numero);
                    numeros.setCubo((long) numero * numero * numero);

                    System.out.println("Número recibido: " + numero);

                    salida.reset();
                    salida.writeObject(numeros);
                    salida.flush();
                }

            } catch (EOFException | SocketException e) {
                System.out.println("El cliente se ha desconectado.");
            } catch (ClassNotFoundException e) {
                System.err.println("Error al recibir el objeto: " + e.getMessage());
            }

        } catch (IOException e) {
            System.err.println("Error en el servidor: " + e.getMessage());
        }

        System.out.println("Servidor finalizado.");
    }
}
