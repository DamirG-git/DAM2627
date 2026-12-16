package org.dg.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.dg.utils.ApplicationValidator;
import org.hibernate.annotations.ColumnDefault;

@Entity
@Table(name = "books")
public class Book {
    @Id
    @Column(name = "isbn", nullable = false, length = 13)
    private String isbn;

    public static ApplicationValidator.ResultValue<String> validateIsbn(String isbn) {
        return ApplicationValidator.basicStringVerification("book isbn", isbn, null, 13, null, false);
    }


    @Column(name = "title", nullable = false, length = 90)
    private String title;

    public static ApplicationValidator.ResultValue<String> validateTitle(String title) {
        return ApplicationValidator.basicStringVerification("book title", title, null, 90, null, false);
    }

    @ColumnDefault("1")
    @Column(name = "copies")
    private Integer copies;

    public static ApplicationValidator.ResultValue<Integer> validateCopies(String copies) {
        return ApplicationValidator.basicIntegerVerification("book copies", copies, 1, null, true);
    }

    @Column(name = "outline")
    private String outline;

    public static ApplicationValidator.ResultValue<String> validateOutline(String outline) {
        return ApplicationValidator.basicStringVerification("book outline", outline, null, 255, null, true);
    }

    @Column(name = "publisher", length = 60)
    private String publisher;

    public static ApplicationValidator.ResultValue<String> validatePublisher(String publisher) {
        return ApplicationValidator.basicStringVerification("book publisher", publisher, null, 60, null, true);
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Integer getCopies() {
        return copies;
    }

    public void setCopies(Integer copies) {
        this.copies = copies;
    }

    public String getOutline() {
        return outline;
    }

    public void setOutline(String outline) {
        this.outline = outline;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

}