package ejercicio1;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Testigo testigo = new Testigo();

        Thread c3 = new Thread(new Corredor(3, testigo));
        Thread c2 = new Thread(new Corredor(2, testigo));
        Thread c1 = new Thread(new Corredor(1, testigo));

        c3.start();
        c2.start();
        c1.start();

        c1.join();
        c2.join();
        c3.join();
    }
}
