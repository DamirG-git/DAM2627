package org.dg.controller;

import org.dg.entities.Book;
import org.dg.entities.User;
import org.dg.service.LendingService;
import org.dg.utils.AbstractLogger;
import org.dg.utils.ApplicationLogger;

import java.util.Locale;

public class LendingController extends AbstractLogger {

    private final LendingService lendingService;

    public LendingController(ApplicationLogger logger) {
        super(logger);
        lendingService = new LendingService();
    }

    public LendingController(ApplicationLogger logger, LendingService lendingService) {
        super(logger);
        this.lendingService = lendingService;
    }


    public static final int RENT_BOOK_ARG_COUNT = 3;
    public static final String INFO_HELP_LENDING_INST = "   -rent <book isbn> <userId> to rent a book for a user.";
    public static final String INFO_SUCCESS_CREATED_LENDING = "Lending successfully created, lending ID: ";


    public static final String WARN_MISSING_ARGS_LENDING = "Missing arguments to rent a book!\n";
    public static final String WARN_INPUT_VALIDATION_FAILED = "Input contained errors! \n";


    public static final String WARN_BOOK_NOT_FOUND_FORMAT_ISBN = "Book with isbn (%s) not found!\n";
    public static final String WARN_USER_NOT_FOUND_FORMAT_USERID = "User with id (%s) not found!\n";
    public static final String WARN_NO_USER_OR_BOOK_FOUND_FORMAT_USERID_ISBN = "No user with id (%s) found, nor book with ISBN (%s)!\n";
    public static final String WARN_USER_SURPASSED_LENDING_LIMIT_FORMAT_USERID = "User (%s) surpassed lending limit of %d!";
    public static final String WARN_BOOK_OUT_OF_COPIES_FORMAT_BOOKNAME_COPIES_COPLEND = "Book (%s) has %d copies, currently rented are %d, none are left to rent!\n";


    public void rentBook(String[] args) {

        if (args.length < RENT_BOOK_ARG_COUNT) {
            logWarning(WARN_MISSING_ARGS_LENDING);
            logInfo(INFO_HELP_LENDING_INST);
            return;
        }
        var validatedUserAndBook = validateLendingArgs(args);
        if(validatedUserAndBook==null) return;
        var isbn = validatedUserAndBook.bookIsbn;
        var userId = validatedUserAndBook.userId;

        var result = lendingService.lendBook(isbn, userId);
        switch (result.code) {
            case SUCCESS ->
                    logInfo(INFO_SUCCESS_CREATED_LENDING+result.lendingCode);
            case WARN_NO_BOOK_FOUND ->
                    logWarning(String.format(
                            WARN_BOOK_NOT_FOUND_FORMAT_ISBN,
                            isbn));
            case WARN_NO_USER_FOUND ->
                    logWarning(String.format(
                            WARN_USER_NOT_FOUND_FORMAT_USERID,
                            userId));
            case WARN_NO_BOOK_OR_USER ->
                    logWarning(String.format(
                            WARN_NO_USER_OR_BOOK_FOUND_FORMAT_USERID_ISBN,
                            userId, isbn));
            case WARN_USER_OVER_RENT_LIMIT ->
                    logWarning(String.format(
                            WARN_USER_SURPASSED_LENDING_LIMIT_FORMAT_USERID,
                            userId, LendingService.RENT_LIMIT_PER_USER));
            case WARN_NO_FREE_COPIES ->
                    logWarning(String.format(
                            WARN_BOOK_OUT_OF_COPIES_FORMAT_BOOKNAME_COPIES_COPLEND,
                            result.bookName,result.bookCopies, result.lendingsOnBook));
            case ERROR_ON_LENDING -> {
                logError(ERROR_ON_RETURNING_BOOK + result.dbException.getMessage());
                logWarning(WARN_EX_ON_RETURN+result.dbException.getClass().getSimpleName());
            }
        }
    }

    public static final int RETURN_BOOK_ARG_COUNT = 3;
    public static final String INFO_HELP_RETURN_INST = "   --return <book isbn> <userId> to return a book.";


    public static final String INFO_SUCCESS_RETURN = "Successfully returned a book: ";


    public static final String WARN_MISSING_ARGS_RETURN = "Missing arguments to return a book!\n";
    public static final String WARN_LENDING_NOT_FOUND_FORMAT_USERID_BOOKNAME = "Lending not found for user %s with book %s!\n";

    public static final String ERROR_ON_RETURNING_BOOK ="DB thrown exception on trying to return a book!\n";
    public static final String WARN_EX_ON_RETURN = "Error on returning the book: ";

    public void returnBook(String[] args) {
        if (args.length < RETURN_BOOK_ARG_COUNT) {
            logWarning(WARN_MISSING_ARGS_RETURN);
            logInfo(INFO_HELP_RETURN_INST);
            return;
        }

        var validatedUserAndBook = validateLendingArgs(args);
        if(validatedUserAndBook==null) return;
        var isbn = validatedUserAndBook.bookIsbn;
        var userId = validatedUserAndBook.userId;

        var result = lendingService.returnBook(isbn,userId);

        switch (result.code) {
            case SUCCESS ->
                    logInfo(INFO_SUCCESS_RETURN+result.bookName);
            case WARN_NO_BOOK_FOUND ->
                    logInfo(String.format(WARN_BOOK_NOT_FOUND_FORMAT_ISBN,
                            isbn));
            case WARN_NO_USER_FOUND ->
                    logWarning(String.format(
                            WARN_USER_NOT_FOUND_FORMAT_USERID,
                            userId));
            case WARN_NO_BOOK_OR_USER ->
                    logWarning(String.format(
                            WARN_NO_USER_OR_BOOK_FOUND_FORMAT_USERID_ISBN,
                            userId, isbn));
            case WARN_NO_LENDING_FOR_USER_FOUND ->
                    logWarning(String.format(WARN_LENDING_NOT_FOUND_FORMAT_USERID_BOOKNAME,userId,result.bookName));
            case ERROR_ON_RETURNING_BOOK -> {
                logError(ERROR_ON_RETURNING_BOOK + result.dbException.getMessage());
                logWarning(WARN_EX_ON_RETURN+result.dbException.getClass().getSimpleName());
            }

        }

    }

    private record ValidatedLendingArgs(
            String bookIsbn,
            String userId
    ) {}

    private ValidatedLendingArgs validateLendingArgs(String[] args) {

        var bookResult = Book.validateIsbn(args[1]);
        var userResult = User.validateCode(args[2]);

        if (bookResult.message() != null || userResult.message() != null) {
            logWarning(WARN_INPUT_VALIDATION_FAILED
                    + bookResult.message()
                    + userResult.message());
            return null;
        }

        return new ValidatedLendingArgs(
                bookResult.result().toUpperCase(Locale.ROOT),
                userResult.result().toUpperCase(Locale.ROOT)
        );
    }
}
