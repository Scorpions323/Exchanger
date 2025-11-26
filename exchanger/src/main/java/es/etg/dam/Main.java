package es.etg.dam;

import java.util.concurrent.Exchanger;

public class Main {

    public static void main(String[] args) {

        Exchanger<String> exchanger = new Exchanger<>();

        Hilo hilo1 = new Hilo(exchanger, "Hola!", "HiloA");
        Hilo hilo2 = new Hilo(exchanger, "Adios", "HiloB");

        hilo1.start();
        hilo2.start();
    }
}
