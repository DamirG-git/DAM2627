package org.dg.dto;

public class ReturnBookResult {
    public String bookName;
    public int lendingCode;

    public ReturnBookCode code;

    public String errorMessage;
    public String dbException;

    public enum ReturnBookCode {
        SUCCESS,
        WARN_INPUT_VALIDATION_FAILED,
        WARN_NO_USER_FOUND,
        WARN_NO_BOOK_FOUND,
        WARN_NO_BOOK_OR_USER,
        WARN_NO_LENDING_FOR_USER_FOUND,
        ERROR_ON_RETURNING_BOOK
    }
}




