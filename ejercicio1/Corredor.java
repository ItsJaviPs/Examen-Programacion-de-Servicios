package ejercicio1;

public class Corredor implements Runnable {
    private final int dorsal;
    private final Testigo testigo;

    public Corredor(int dorsal, Testigo testigo) {
        this.dorsal = dorsal;
        this.testigo = testigo;
    }

    @Override
    public void run() {
        synchronized (testigo) {
            while (testigo.getTurno() != dorsal) {
                try {
                    testigo.wait();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }

            System.out.println("Corredor " + dorsal + " corriendo...");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }

            System.out.println("Corredor " + dorsal + "entrega el testigo.");
            testigo.siguienteTurno();
            testigo.notifyAll();
        }
    }
}
