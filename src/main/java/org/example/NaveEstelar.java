package org.example;

public class NaveEstelar implements Runnable {
    private String tipo;
    private int metrosAvanzados = 0;
    private int tirada = 1;
    private static final int LIMITE = 200;
    private BatallaEspacial batalla;

    public NaveEstelar(String tipo, BatallaEspacial batalla) {
        this.tipo = tipo;
        this.batalla = batalla;
    }

    @Override
    public void run() {
        while (tirada <= LIMITE) {
            int avance = (int) (Math.random() * 10) + 1;
            synchronized (batalla) {
                metrosAvanzados += avance;
                System.out.println("Nave " + tipo + ": Tirada " + tirada
                        + " - Ha avanzado " + metrosAvanzados + " metros!");
                tirada++;
            }
            try { Thread.sleep(20); } catch (InterruptedException e) {}
        }
        synchronized (batalla) {
            System.out.println("Nave " + tipo + ": Batalla espacial finalizada.");
            batalla.registrarResultado(tipo, metrosAvanzados);
        }
    }
}
