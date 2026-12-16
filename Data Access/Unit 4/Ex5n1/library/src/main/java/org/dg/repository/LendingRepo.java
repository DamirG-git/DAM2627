package org.dg.repository;

import org.dg.database.Connection;
import org.dg.entities.Lending;

import java.time.LocalDate;

public class LendingRepo extends AbstractRepo {

    public LendingRepo() {
        super(Connection.getInstance());
    }

    public LendingRepo(Connection connection) {
        super(connection);
    }


    public long findLendingsByUserId(String userId)
    {
        try(var session = connection.getSession()){

            var result = session.createQuery("select count(*) from Lending where borrower.id  = :userId", Long.class);
            result.setParameter("userId", userId);
            return result.getSingleResult();
        }
    }

    public long findLendingsByBookId(String bookId)
    {
        try(var session = connection.getSession()){
            var query = session.createQuery("select count(*) from Lending where book.id = :bookId", Long.class);
            query.setParameter("bookId", bookId);
            return query.getSingleResult();
        }
    }

    public Lending findLendingByBookIdAndUserId(String bookId, String userId)
    {
        try(var session = connection.getSession()){
            var query = session.createQuery("select Lending from Lending where book.id = :bookId and borrower.id = :userId and returningdate = null", Lending.class);
            query.setParameter("bookId", bookId);
            query.setParameter("userId", userId);
            return query.getSingleResult();
        }
    }

    public void setLendingReturnDate(Lending lending)
    {
        try(var session = connection.getSession()){
            var dbLend = session.find(Lending.class,lending.getId());
            dbLend.setReturningdate(LocalDate.now());
        }
    }

    public Integer createLending(Lending lending)
    {
        try(var session = connection.getSession()){
            session.persist(lending);
            session.flush();
            return lending.getId();
        }
    }

}
