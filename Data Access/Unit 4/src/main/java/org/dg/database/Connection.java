package org.dg.database;

import org.hibernate.Session;
import org.hibernate.cfg.Configuration;

import java.util.logging.Level;

public class Connection {


    public static class BDConnectionException extends RuntimeException {
        public BDConnectionException(String message) {
            super(message);
        }
    }

    private final org.hibernate.SessionFactory SESSION_FACTORY;

    @SuppressWarnings("unused")

    private Connection() {
        java.util.logging.Logger logger =
                java.util.logging.Logger.getLogger("org.hibernate");
        logger.setLevel(Level.SEVERE);
       SESSION_FACTORY = new Configuration().configure().buildSessionFactory();
    }

    private static Connection instance;

    public static synchronized Connection getInstance() {
        if(instance == null){
            return instance = new Connection();
        }
        return instance;
    }

    public Session getSession() {
        var session = SESSION_FACTORY.openSession();
        if(session == null){
            throw new BDConnectionException("Unable to create session");
        }
        return session;
    }
}
