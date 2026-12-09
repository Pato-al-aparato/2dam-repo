package actividades.Intercambio;
import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Cliente {
    public static void main(String[] args) {
        String host = "localhost";
        int puerto = 6000;

        try (Socket cliente = new Socket(host, puerto);
             Scanner sc = new Scanner(System.in)) {

            System.out.println("Conectado al servidor.");

            ObjectOutputStream salida = new ObjectOutputStream(cliente.getOutputStream());
            ObjectInputStream entrada = new ObjectInputStream(cliente.getInputStream());

            int numero;

            do {
                System.out.print("Introduce un número (<= 0 para salir): ");
                numero = Integer.parseInt(sc.nextLine());

                Numeros numeros = new Numeros(numero, 0, 0);

                salida.reset();
                salida.writeObject(numeros);
                salida.flush();

                if (numero > 0) {

                    Numeros resultado = (Numeros) entrada.readObject();

                    System.out.println("Cuadrado: " + resultado.getCuadrado());
                    System.out.println("Cubo: " + resultado.getCubo());
                }

            } while (numero > 0);

            System.out.println("Cliente finalizado.");

        } catch (ConnectException e) {
            System.err.println("Error: el servidor no está iniciado.");
        } catch (EOFException | SocketException e) {
            System.err.println("Se ha perdido la conexión con el servidor.");
        } catch (NumberFormatException e) {
            System.err.println("Error: debes introducir un número entero válido.");
        } catch (ClassNotFoundException e) {
            System.err.println("Error al recibir el objeto: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("Error de comunicación: " + e.getMessage());
        }
    }
}

