package org.dg.service;

import org.dg.dto.LendBookResult;
import org.dg.dto.ReturnBookResult;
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

    public LendBookResult lendBook(String isbnRaw, String userIdRaw) {

        var response = new LendBookResult();
        var userResult = User.validateCode(userIdRaw);
        var isbnResult = Book.validateIsbn(isbnRaw);

        if (isbnResult.message() != null || userResult.message() != null) {
            response.code = LendBookResult.LendBookCode.WARN_INPUT_VALIDATION_FAILED;
            response.errorMessage = isbnResult.message() + userResult.message();
            return response;
        }

        var isbn = isbnResult.result();
        var userId = userResult.result();

        var book = bookRepo.findById(Book.class, isbn);
        var user = userRepo.findById(User.class, userId);


        if (book == null && user == null) {
            response.code = LendBookResult.LendBookCode.WARN_NO_BOOK_OR_USER;
            return response;
        }

        if (book == null) {
            response.code = LendBookResult.LendBookCode.WARN_NO_BOOK_FOUND;
            return response;
        }

        if (user == null) {
            response.code = LendBookResult.LendBookCode.WARN_NO_USER_FOUND;
            return response;
        }

        var lendings = lendingRepo.findLendingsByUserId(userId);

        if (lendings >= RENT_LIMIT_PER_USER) {
            response.bookTitle = user.getName();
            response.code = LendBookResult.LendBookCode.WARN_USER_OVER_RENT_LIMIT;
            return response;
        }

        var bookLendings = lendingRepo.findLendingsByBookId(isbn);
        if (bookLendings >= book.getCopies()) {
            response.bookCopiesCount = book.getCopies();
            response.bookTitle = book.getTitle();
            response.lendingsOnBookCount = bookLendings;
            response.code = LendBookResult.LendBookCode.WARN_NO_FREE_COPIES;
            return response;
        }

        return createLending(book, user, response);
    }

    private LendBookResult createLending(Book book, User user, LendBookResult response) {
        var lending = new Lending();
        lending.setBook(book);
        lending.setBorrower(user);
        lending.setLendingdate(LocalDate.now(ZoneId.of("UTC")));
        try {
            response.lendingId = lendingRepo.createLending(lending);
        } catch (Exception ex) {
            response.code = LendBookResult.LendBookCode.ERROR_ON_LENDING;
            response.dbException = ex.getClass().getSimpleName();
            return response;
        }

        response.code = LendBookResult.LendBookCode.SUCCESS;
        return response;
    }


    public ReturnBookResult returnBook(String isbnRaw, String userIdRaw) {

        var response = new ReturnBookResult();
        var userResult = User.validateCode(userIdRaw);
        var isbnResult = Book.validateIsbn(isbnRaw);

        if (isbnResult.message() != null || userResult.message() != null) {
            response.code = ReturnBookResult.ReturnBookCode.WARN_INPUT_VALIDATION_FAILED;
            response.errorMessage = isbnResult.message() + userResult.message();
            return response;
        }

        var isbn = isbnResult.result();
        var userId = userResult.result();

        var book = bookRepo.findById(Book.class, isbn);
        var user = userRepo.findById(User.class, userId);

        if (book == null && user == null) {
            response.code = ReturnBookResult.ReturnBookCode.WARN_NO_BOOK_OR_USER;
            return response;
        }

        if (book == null) {
            response.code = ReturnBookResult.ReturnBookCode.WARN_NO_BOOK_FOUND;
            return response;
        }

        if (user == null) {
            response.code = ReturnBookResult.ReturnBookCode.WARN_NO_USER_FOUND;
            return response;
        }

        response.bookName = book.getTitle();

        var lending = lendingRepo.findLendingByBookIdAndUserId(isbn, userId);
        if (lending == null) {
            response.code = ReturnBookResult.ReturnBookCode.WARN_NO_LENDING_FOR_USER_FOUND;
            return response;
        }
        response.lendingCode = lending.getId();

        try {
            lendingRepo.setLendingReturnDate(lending);
            response.code = ReturnBookResult.ReturnBookCode.SUCCESS;
            return response;
        } catch (Exception ex) {
            response.code = ReturnBookResult.ReturnBookCode.ERROR_ON_RETURNING_BOOK;
            response.dbException = ex.getClass().getSimpleName();
            return response;
        }
    }


}
