package org.dg.repository;

import org.dg.database.Connection;

public class AbstractRepo {

    protected final Connection connection;

    public AbstractRepo(Connection connection) {
        this.connection = connection;
    }


    public <T, V> T findById(Class<T> object, V value) {
        try(var session = connection.getSession()){
            return session.find(object,value);
        }
    }

}
