package org.dg.service;

import org.dg.entities.Book;
import org.dg.entities.Lending;
import org.dg.entities.User;
import org.dg.repository.BookRepo;
import org.dg.repository.LendingRepo;
import org.dg.repository.UserRepo;

import java.time.LocalDate;
import java.time.ZoneId;

public class LendingService {

    private final BookRepo bookRepo;
    private final UserRepo userRepo;
    private final LendingRepo lendingRepo;

    public LendingService() {
        userRepo = new UserRepo();
        bookRepo = new BookRepo();
        lendingRepo = new LendingRepo();
    }


    public LendingService(BookRepo bookRepo, UserRepo userRepo, LendingRepo lendingRepo) {
        this.bookRepo = bookRepo;
        this.userRepo = userRepo;
        this.lendingRepo = lendingRepo;
    }

    public static final int RENT_LIMIT_PER_USER = 3;


    public static class LendBookResult {
        public String bookName;
        public int bookCopies;

        public long lendingsOnBook;
        public int lendingCode;
        public LendBookCode code;

        public Exception dbException;

    }

    public enum LendBookCode {
        SUCCESS,
        WARN_NO_USER_FOUND,
        WARN_NO_BOOK_FOUND,
        WARN_NO_BOOK_OR_USER,
        WARN_NO_FREE_COPIES,
        WARN_USER_OVER_RENT_LIMIT,
        ERROR_ON_LENDING
    }


    public LendBookResult lendBook(String bookIsbn, String userId) {

        var response = new LendBookResult();

        var book = bookRepo.findById(bookIsbn);
        var user = userRepo.findById(userId);

        if (book == null && user == null) {
            response.code = LendBookCode.WARN_NO_BOOK_OR_USER;
            return response;
        }

        if (book == null) {
            response.code = LendBookCode.WARN_NO_BOOK_FOUND;
            return response;
        }

        if (user == null) {
            response.code = LendBookCode.WARN_NO_USER_FOUND;
            return response;
        }

        var lendings = lendingRepo.findLendingsByUserId(userId);

        if (lendings >= RENT_LIMIT_PER_USER) {
            response.bookName = user.getName();
            response.code = LendBookCode.WARN_USER_OVER_RENT_LIMIT;
            return response;
        }

        var bookLendings = lendingRepo.findLendingsByBookId(bookIsbn);
        if (bookLendings >= book.getCopies()) {
            response.bookCopies = book.getCopies();
            response.bookName = book.getTitle();
            response.lendingsOnBook = bookLendings;
            response.code = LendBookCode.WARN_NO_FREE_COPIES;
            return response;
        }

        return createLending(book, user, response);
    }

    private LendBookResult createLending(Book book, User user, LendBookResult response) {
        var lending = new Lending();
        lending.setBook(book);
        lending.setBorrower(user);
        lending.setLendingdate(LocalDate.now(ZoneId.of("UTC")));
        try{
            response.lendingCode = lendingRepo.createLending(lending);
        }catch (Exception ex){
            response.code = LendBookCode.ERROR_ON_LENDING;
            response.dbException = ex;
            return response;
        }

        response.code = LendBookCode.SUCCESS;
        return response;
    }


    public enum ReturnBookCode {
        SUCCESS,
        WARN_NO_USER_FOUND,
        WARN_NO_BOOK_FOUND,
        WARN_NO_BOOK_OR_USER,
        WARN_NO_LENDING_FOR_USER_FOUND,
        ERROR_ON_RETURNING_BOOK
    }

    public static class ReturnBookResult {
        public String bookName;
        public int lendingCode;
        public ReturnBookCode code;

        public Exception dbException;
    }

    public ReturnBookResult returnBook(String isbn, String userId) {

        var response = new ReturnBookResult();
        var book = bookRepo.findById(isbn);
        var user = userRepo.findById(userId);

        if (book == null && user == null) {
            response.code = ReturnBookCode.WARN_NO_BOOK_OR_USER;
            return response;
        }

        if (book == null) {
            response.code = ReturnBookCode.WARN_NO_BOOK_FOUND;
            return response;
        }

        if (user == null) {
            response.code = ReturnBookCode.WARN_NO_USER_FOUND;
            return response;
        }

        response.bookName = book.getTitle();

        var lending = lendingRepo.findLendingByBookIdAndUserId(isbn, userId);
        if (lending == null) {
            response.code = ReturnBookCode.WARN_NO_LENDING_FOR_USER_FOUND;
            return response;
        }
        response.lendingCode = lending.getId();

        try{
            lendingRepo.setLendingReturnDate(lending);
            response.code = ReturnBookCode.SUCCESS;
            return response;
        }catch (Exception ex){
            response.code = ReturnBookCode.ERROR_ON_RETURNING_BOOK;
            response.dbException = ex;
            return response;
        }
    }


}
