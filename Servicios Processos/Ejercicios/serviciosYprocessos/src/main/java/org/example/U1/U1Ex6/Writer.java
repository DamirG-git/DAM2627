package org.example.U1.U1Ex6;

import java.util.Random;

public class Writer implements Runnable {


    final Log log;
    int id;

    public Writer(int id, Log log) {
        this.log = log;
        this.id = id;
    }

    @Override
    public void run() {
        Random r = new Random();
        // Escribimos en el log 100 mensajes; WHY 100?? The behaviour is seen on 10.
        for (int i = 1; i <= 20; i++) {
            // Another option.
            synchronized (log) {
                log.escribir(id, "Este es mi mensaje número " + i);
            }
            try {
                Thread.sleep(r.nextInt(0, 11)); //Haciendo esperas entre 0 y 10 milisegunods
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

}
