package org.dg.repository;

import org.dg.database.Connection;
import org.dg.entities.Book;

public class BookRepo extends AbstractRepo {

    public BookRepo(){
        super(Connection.getInstance());
    }

    public BookRepo(Connection connection) {
        super(connection);
    }
}
