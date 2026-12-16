package org.dg.entities;

import jakarta.persistence.*;
import org.dg.utils.ApplicationValidator;

import java.time.LocalDate;

@Entity
@Table(name = "lendings")
public class Lending {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    public static ApplicationValidator.ResultValue<Integer> validateId(String id) {
        return ApplicationValidator.basicIntegerVerification("lending id", id, null, null, false);
    }

    @Column(name = "lendingdate", nullable = false)
    private LocalDate lendingdate;

    public static ApplicationValidator.ResultValue<LocalDate> validateLendingDate(String date, LocalDate min, LocalDate max) {
        return ApplicationValidator.basicDateVerification("lending date", date, min, max,false);
    }

    @Column(name = "returningdate")
    private LocalDate returningdate;

    public static ApplicationValidator.ResultValue<LocalDate> validateReturnDate(String date, LocalDate min, LocalDate max) {
        return ApplicationValidator.basicDateVerification("return date", date, min, max,true);
    }

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "book", nullable = false)
    private Book book;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "borrower", nullable = false)
    private User borrower;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public LocalDate getLendingdate() {
        return lendingdate;
    }

    public void setLendingdate(LocalDate lendingdate) {
        this.lendingdate = lendingdate;
    }

    public LocalDate getReturningdate() {
        return returningdate;
    }

    public void setReturningdate(LocalDate returningdate) {
        this.returningdate = returningdate;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public User getBorrower() {
        return borrower;
    }

    public void setBorrower(User borrower) {
        this.borrower = borrower;
    }

}