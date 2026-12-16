package org.example.U1.U1Ex6;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        Log l = new Log();
        List<Thread> threads = new ArrayList<>();

        for(int i = 1; i <= 5; i++){
            Thread t = new Thread(new Writer(i, l));
            t.start();
            threads.add(t);
        }

        for(Thread t : threads){
            try {
                t.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println("Hilos finalizados");
        l.cerrar();
    }
}
