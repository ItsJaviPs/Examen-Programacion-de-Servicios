package ejercicio3;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class Cliente {
    public static void main(String[] args) {
        try (Socket socket = new Socket("localhost", 6000);
             BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter salida = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader teclado = new BufferedReader(new InputStreamReader(System.in))) {

            System.out.println("Operaciones: SUMA, RESTA, MULT, DIV (ej: SUMA 10 5). FIN para terminar.");

            String linea;
            while ((linea = teclado.readLine()) != null) {
                salida.println(linea);
                String respuesta = entrada.readLine();
                System.out.println("Respuesta: " + respuesta);
                if (respuesta == null || respuesta.equals("BYE")) {
                    break;
                }
            }
        } catch (IOException e) {
            System.out.println("Error en el cliente: " + e.getMessage());
        }
    }
}
