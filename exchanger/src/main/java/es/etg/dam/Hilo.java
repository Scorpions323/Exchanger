package es.etg.dam;

import java.util.concurrent.Exchanger;

public class Hilo extends Thread {

    private final Exchanger<String> exchanger;
    private final String mensajeEnviar;
    private String mensajeRecibido;
    private static final String RECIBIR =" ha recibido: ";

    public Hilo(Exchanger<String> exchanger, String mensajeEnviar, String nombre) {
        super(nombre);
        this.exchanger = exchanger;
        this.mensajeEnviar = mensajeEnviar;
    }

    @Override
    public void run() {
        try {
            mensajeRecibido = exchanger.exchange(mensajeEnviar);
            System.out.println(getName() + RECIBIR + mensajeRecibido);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
