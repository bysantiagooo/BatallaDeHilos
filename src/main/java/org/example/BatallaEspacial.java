package org.example;

import java.util.*;

public class BatallaEspacial {
    private Map<String, Integer> resultados = new HashMap<>();

    public static void main(String[] args) {
        BatallaEspacial batalla = new BatallaEspacial();
        Thread zorg = new Thread(new NaveEstelar("Zorg", batalla));
        Thread blip = new Thread(new NaveEstelar("Blip", batalla));

        zorg.start();
        blip.start();

        try {
            zorg.join();
            blip.join();
        } catch (InterruptedException e) {}

        batalla.mostrarGanador();
    }

    public synchronized void registrarResultado(String tipo, int metros) {
        resultados.put(tipo, metros);
    }

    public void mostrarGanador() {
        String ganador = resultados.getOrDefault("Zorg", 0) > resultados.getOrDefault("Blip", 0)
                ? "Nave Zorg" : "Nave Blip";
        System.out.println("Esta batalla la ha ganado " + ganador);
    }
}
