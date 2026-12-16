package org.dg.repository;

import org.dg.database.Connection;
import org.dg.entities.Book;
import org.dg.entities.User;

public class UserRepo extends AbstractRepo {

    public UserRepo() {
        super(Connection.getInstance());
    }

    public UserRepo(Connection connection) {
        super(connection);
    }

    public User findById(String userId) {
        try (var session = connection.getSession()) {
            return session.find(User.class, userId);
        }
    }

}
