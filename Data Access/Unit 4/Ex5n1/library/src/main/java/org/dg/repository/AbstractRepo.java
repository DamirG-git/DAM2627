package org.dg.repository;

import org.dg.database.Connection;

public class AbstractRepo {

    protected final Connection connection;

    public AbstractRepo(Connection connection) {
        this.connection = connection;
    }

}
