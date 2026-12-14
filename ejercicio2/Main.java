package ejercicio2;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        CuentaBancaria cuenta = new CuentaBancaria();

        Thread[] hilos = new Thread[4];
        for (int i = 0; i < hilos.length; i++) {
            hilos[i] = new Thread(new ClienteBanco(cuenta), "Cliente-" + (i + 1));
            hilos[i].start();
        }

        for (Thread hilo : hilos) {
            hilo.join();
        }

        System.out.println(String.format("Operaciones finalizadas. Saldo final: %.2f €", cuenta.getSaldo()));
    }
}
