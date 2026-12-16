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
    public Book findById(String bookId){
        try(var session = connection.getSession()){
            return session.find(Book.class,bookId);
        }
    }

}
