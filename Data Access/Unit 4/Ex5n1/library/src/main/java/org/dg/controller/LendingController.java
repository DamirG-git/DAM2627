package org.dg.controller;

import org.dg.service.LendingService;
import org.dg.utils.AbstractLogger;
import org.dg.utils.ApplicationLogger;


import static org.dg.utils.messages.AppMessages.RentBookMessages.*;
import static org.dg.utils.messages.AppMessages.ReturnBooksMessages.*;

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
    public void rentBook(String[] args) {

        if (args.length < RENT_BOOK_ARG_COUNT) {
            logWarning(WARN_MISSING_ARGS_LENDING);
            logInfo(INFO_HELP_LENDING_INST);
            return;
        }


        var isbn = args[1];
        var userId = args[2];

        var result = lendingService.lendBook(isbn, userId);
        switch (result.code) {
            case SUCCESS ->
                    logInfo(
                            INFO_SUCCESS_CREATED_LENDING+result.lendingId);
            case WARN_INPUT_VALIDATION_FAILED ->
                    logWarning(
                            WARN_INPUT_VALIDATION_FAILED+result.errorMessage);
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
                            WARN_USER_LENDING_LIMIT_FORMAT_USERID,
                            userId, LendingService.RENT_LIMIT_PER_USER));
            case WARN_NO_FREE_COPIES ->
                    logWarning(String.format(
                            WARN_BOOK_OUT_OF_COPIES_FORMAT_BOOKNAME_BOOKCOPIES_LENTCOUNT,
                            result.bookTitle,result.bookCopiesCount, result.lendingsOnBookCount));
            case ERROR_ON_LENDING -> {
                logError(ERROR_ON_RETURNING_BOOK + result.dbException);
                logWarning(WARN_EX_ON_RETURN+result.dbException.getClass().getSimpleName());
            }
        }
    }

    public static final int RETURN_BOOK_ARG_COUNT = 3;
    public void returnBook(String[] args) {
        if (args.length < RETURN_BOOK_ARG_COUNT) {
            logWarning(WARN_MISSING_ARGS_RETURN);
            logInfo(INFO_HELP_RETURN_INST);
            return;
        }

        var isbn = args[1];
        var userId = args[2];

        var result = lendingService.returnBook(isbn,userId);

        switch (result.code) {
            case SUCCESS ->
                    logInfo(INFO_SUCCESS_RETURN+result.bookName);
            case WARN_INPUT_VALIDATION_FAILED ->
                    logWarning(
                            WARN_INPUT_VALIDATION_FAILED+result.errorMessage);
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
                logError(ERROR_ON_RETURNING_BOOK + result);
                logWarning(WARN_EX_ON_RETURN+result.dbException.getClass().getSimpleName());
            }

        }

    }


}
