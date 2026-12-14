package ejercicio2;

import java.util.Random;

public class ClienteBanco implements Runnable {
    private final CuentaBancaria cuenta;
    private final Random random = new Random();

    public ClienteBanco(CuentaBancaria cuenta) {
        this.cuenta = cuenta;
    }

    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            double cantidad = 100 + random.nextInt(301); // de 100 a 400
            if (random.nextBoolean()) {
                cuenta.ingresar(cantidad);
            } else {
                cuenta.retirar(cantidad);
            }
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}
