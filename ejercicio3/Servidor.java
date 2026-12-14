package ejercicio3;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Servidor {
    public static void main(String[] args) {
        try (ServerSocket servidor = new ServerSocket(6000)) {
            System.out.println("Servidor escuchando en el puerto 6000...");

            while (true) {
                try (Socket cliente = servidor.accept();
                     BufferedReader entrada = new BufferedReader(new InputStreamReader(cliente.getInputStream()));
                     PrintWriter salida = new PrintWriter(cliente.getOutputStream(), true)) {

                    System.out.println("Cliente conectado.");
                    String linea;
                    while ((linea = entrada.readLine()) != null) {
                        String respuesta = procesar(linea.trim());
                        salida.println(respuesta);
                        if (respuesta.equals("BYE")) {
                            break;
                        }
                    }
                    System.out.println("Cliente desconectado.");
                }
            }
        } catch (IOException e) {
            System.out.println("Error en el servidor: " + e.getMessage());
        }
    }

    private static String procesar(String linea) {
        String[] partes = linea.split("\\s+");
        String operacion = partes[0].toUpperCase();

        if (operacion.equals("FIN")) {
            return "BYE";
        }
        if (partes.length != 3) {
            return "ERROR: Formato incorrecto. Use OPERACION NUM1 NUM2";
        }

        double a;
        double b;
        try {
            a = Double.parseDouble(partes[1]);
            b = Double.parseDouble(partes[2]);
        } catch (NumberFormatException e) {
            return "ERROR: Los operandos deben ser números";
        }

        switch (operacion) {
            case "SUMA":
                return String.valueOf(a + b);
            case "RESTA":
                return String.valueOf(a - b);
            case "MULT":
                return String.valueOf(a * b);
            case "DIV":
                if (b == 0) {
                    return "ERROR: División por cero";
                }
                return String.valueOf(a / b);
            default:
                return "ERROR: Operación no válida";
        }
    }
}
