package ejercicio2;

public class CuentaBancaria {
    private double saldo = 1000;

    public synchronized void ingresar(double cantidad) {
        saldo += cantidad;
        System.out.println(String.format("%s ingresa %.2f € | Saldo actual: %.2f €",
                Thread.currentThread().getName(), cantidad, saldo));
    }

    public synchronized void retirar(double cantidad) {
        if (cantidad > saldo) {
            System.out.println("Saldo insuficiente para " + Thread.currentThread().getName()
                    + " (intento de retirar " + String.format("%.2f", cantidad) + " €)");
            return;
        }
        saldo -= cantidad;
        System.out.println(String.format("%s retira %.2f € | Saldo actual: %.2f €",
                Thread.currentThread().getName(), cantidad, saldo));
    }

    public synchronized double getSaldo() {
        return saldo;
    }
}
