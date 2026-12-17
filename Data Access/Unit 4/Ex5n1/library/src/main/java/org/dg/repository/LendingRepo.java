package org.dg.repository;

import org.dg.database.Connection;
import org.dg.entities.Lending;
import org.hibernate.exception.ConstraintViolationException;

import java.time.LocalDate;
import java.time.ZoneId;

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

            var result = session.createQuery(
                    "select count(*) from Lending " +
                            "where borrower.id  = :userId",
                    Long.class);
            result.setParameter("userId", userId);
            return result.getSingleResult();
        }
    }

    public long findLendingsByBookId(String bookId)
    {
        try(var session = connection.getSession()){
            var query = session.createQuery(
                    "select count(*) from Lending " +
                            "where book.id = :bookId",
                    Long.class);
            query.setParameter("bookId", bookId);
            return query.getSingleResult();
        }
    }

    public Lending findLendingByBookIdAndUserId(String bookId, String userId)
    {
        try (var session = connection.getSession()) {

            var query = session.createQuery(
                    "select l from Lending l " +
                            "where l.book.isbn = :bookId " +
                            "and l.borrower.id = :userId " +
                            "and l.returningdate is null",
                    Lending.class
            );

            query.setParameter("bookId", bookId);
            query.setParameter("userId", userId);

            return query.getSingleResultOrNull();
        }
    }

    public void setLendingReturnDate(Lending lending)
    {
        try(var session = connection.getSession()){
            var transaction = session.beginTransaction();
            try{
                var dbLend = session.find(Lending.class,lending.getId());
                dbLend.setReturningdate(LocalDate.now(ZoneId.of("UTC")));
                transaction.commit();
            }catch (RuntimeException ex){
                if (transaction.isActive()){
                    transaction.rollback();
                }
                throw ex;
            }

        }
    }

    public Integer createLending(Lending lending) {

        try (var session = connection.getSession()) {
            var transaction = session.beginTransaction();

            try {
                session.persist(lending);
                transaction.commit();

                return lending.getId();

            } catch (RuntimeException e) {
                if (transaction.isActive()) {
                    transaction.rollback();
                }
                throw e;
            }
        }
    }

}
