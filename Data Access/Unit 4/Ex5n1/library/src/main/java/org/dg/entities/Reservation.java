package org.dg.entities;

import jakarta.persistence.*;
import org.dg.utils.ApplicationValidator;

import java.time.LocalDate;

@Entity
@Table(name = "reservations")
public class Reservation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    public static ApplicationValidator.ResultValue<Integer> validateId(String id) {
        return ApplicationValidator.basicIntegerVerification("lending id", id, null, null, false);
    }

    @Column(name = "date", nullable = false)
    private LocalDate date;

    public static ApplicationValidator.ResultValue<LocalDate> validateReservationDate(String date, LocalDate min, LocalDate max) {
        return ApplicationValidator.basicDateVerification("lending date", date, min, max,false);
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

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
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