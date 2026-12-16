package org.example.U1.U1Ex6;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class Log {

    PrintWriter printWriter = null;

    static final Path path = Path.of(
            System.getProperty("user.dir"),
            "src", "main", "java", "org", "example", "U1", "files", "output6.txt"
    );

    public Log(){
        try {
            printWriter = new PrintWriter(new FileWriter(path.toFile()));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    //Another option.
    public /*syncronized*/ void escribir (int id, String cadena){
        // Escribimos en el fichero el id y la fecha y hora actual
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("HH:mm:ss yyyy/MM/dd ");
        LocalDateTime now = LocalDateTime.now();
        //All 3 synchronization options
        //synchronized (this){
            printWriter.println("ID: " + id + " - " + dtf.format(now));

            // Hacemos una espera aleatoria entre 1 y 50 milisegundos
            // Esta espera nos ayuda a forzar que se produzcan los problemas de concurrencia
            // y que no se produzcan solo de forma esporádica.
            Random r = new Random();
            try {
                Thread.sleep(r.nextInt(51));
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            // Escribimos la línea
            printWriter.println(cadena);
        //}
    }

    public void cerrar(){
        if(printWriter != null){
            printWriter.close();
        }
    }
}
