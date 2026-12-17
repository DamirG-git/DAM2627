package org.dg.dto;

public class LendBookResult {
    public String bookTitle;
    public int bookCopiesCount;

    public long lendingsOnBookCount;
    public int lendingId;

    public LendBookCode code;

    public String errorMessage;
    public String dbException;

    public enum LendBookCode {
        SUCCESS,
        WARN_INPUT_VALIDATION_FAILED,
        WARN_NO_USER_FOUND,
        WARN_NO_BOOK_FOUND,
        WARN_NO_BOOK_OR_USER,
        WARN_NO_FREE_COPIES,
        WARN_USER_OVER_RENT_LIMIT,
        ERROR_ON_LENDING
    }
}